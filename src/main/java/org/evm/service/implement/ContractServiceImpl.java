package org.evm.service.implement;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.evm.domain.constant.ContractStatus;
import org.evm.domain.dto.request.CreateContractRequest;
import org.evm.domain.dto.request.SignContractRequest;
import org.evm.domain.dto.response.ContractResponse;
import org.evm.domain.entity.Contract;
import org.evm.domain.entity.ContractItem;
import org.evm.domain.entity.ContractSignature;
import org.evm.repository.ContractItemRepository;
import org.evm.repository.ContractRepository;
import org.evm.repository.ContractSignatureRepository;
import org.evm.service.ContractService;
import org.evm.util.AuthUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ContractServiceImpl implements ContractService {

    private final ContractRepository contractRepo;
    private final ContractItemRepository itemRepo;
    private final ContractSignatureRepository sigRepo;
    private final AuthUtils authUtils;
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    @Transactional
    public ContractResponse createContract(CreateContractRequest req) {
        authUtils.getUserAccountFromAuthentication();

        BigDecimal subtotal = calcSubtotal(req);
        BigDecimal discount = nvl(req.getDiscount());
        BigDecimal vat = req.getVat() == null ? BigDecimal.valueOf(10) : req.getVat();
        BigDecimal after = subtotal.subtract(discount).max(BigDecimal.ZERO);
        BigDecimal total = after.add(after.multiply(vat).divide(BigDecimal.valueOf(100)));
        BigDecimal deposit = nvl(req.getDeposit());

        Contract contract = Contract.builder()
                .code(nextCode())
                .orderId(req.getOrderId())
                .buyerId(req.getBuyerId())
                .sellerDealerId(req.getSellerDealerId())
                .vehicleId(req.getVehicleId())
                .subtotal(subtotal)
                .discount(discount)
                .vat(vat)
                .total(total)
                .deposit(deposit)
                .paymentMethod(req.getPaymentMethod())
                .status(ContractStatus.DRAFT)
                .notes(req.getNotes())
                .build();

        Contract c = contractRepo.save(contract);

        if (req.getExtraItems() != null) {
            List<ContractItem> items = req.getExtraItems().stream()
                    .map(it -> ContractItem.builder()
                            .contractId(c.getId())
                            .itemName(it.getItemName())
                            .qty(it.getQty() == null ? 1 : it.getQty())
                            .unitPrice(nvl(it.getUnitPrice()))
                            .amount(nvl(it.getUnitPrice())
                                    .multiply(BigDecimal.valueOf(it.getQty() == null ? 1 : it.getQty())))
                            .build())
                    .collect(Collectors.toList());
            itemRepo.saveAll(items);
        }

        return toResponse(c);
    }

    @Override
    public ContractResponse getContract(UUID id) {
        Contract c = contractRepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Contract not found"));
        return toResponse(c);
    }

    @Override
    @Transactional
    public ContractResponse signContract(SignContractRequest req) {
        Contract c = contractRepo.findById(req.getContractId())
                .orElseThrow(() -> new IllegalArgumentException("Contract not found"));
        if (c.getStatus() == ContractStatus.CANCELLED) {
            throw new IllegalStateException("Contract cancelled");
        }

        String meta = null;
        try {
            meta = req.getSignaturePayload() == null ? null : objectMapper.writeValueAsString(req.getSignaturePayload());
        } catch (Exception ignored) {
        }

        sigRepo.save(ContractSignature.builder()
                .contractId(c.getId())
                .signerRole(req.getSignerRole())
                .signerName(req.getSignerName())
                .signerIdNo(req.getSignerIdNo())
                .signatureMeta(meta)
                .build());

        var sigs = sigRepo.findByContractId(c.getId());
        boolean hasBuyer = sigs.stream().anyMatch(s -> "BUYER".equalsIgnoreCase(s.getSignerRole()));
        boolean hasSeller = sigs.stream().anyMatch(s -> "SELLER".equalsIgnoreCase(s.getSignerRole()));

        if (hasBuyer && hasSeller) {
            c.setStatus(ContractStatus.COMPLETED);
            c.setSignedAt(Instant.now());
        } else {
            c.setStatus(ContractStatus.PENDING);
        }

        contractRepo.save(c);
        return toResponse(c);
    }

    @Override
    @Transactional
    public ContractResponse cancelContract(UUID id, String reason) {
        Contract c = contractRepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Contract not found"));
        c.setStatus(ContractStatus.CANCELLED);
        c.setNotes((c.getNotes() == null ? "" : c.getNotes() + "\n") + "Cancel reason: " + reason);
        contractRepo.save(c);
        return toResponse(c);
    }

    @Override
    public String generateContractPdf(UUID id) {
        Contract c = contractRepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Contract not found"));
        String url = "/files/contracts/" + c.getCode() + ".pdf";
        c.setPdfUrl(url);
        contractRepo.save(c);
        return url;
    }

    private String nextCode() {
        String date = DateTimeFormatter.ofPattern("yyMMdd").format(LocalDate.now());
        String rand = String.valueOf((int) (Math.random() * 9000) + 1000);
        return "CTR-" + date + "-" + rand;
    }

    private BigDecimal calcSubtotal(CreateContractRequest req) {
        BigDecimal sum = BigDecimal.ZERO;
        if (req.getExtraItems() != null) {
            for (var it : req.getExtraItems()) {
                BigDecimal price = nvl(it.getUnitPrice());
                int qty = it.getQty() == null ? 1 : it.getQty();
                sum = sum.add(price.multiply(BigDecimal.valueOf(qty)));
            }
        }
        return sum;
    }

    private BigDecimal nvl(BigDecimal v) {
        return v == null ? BigDecimal.ZERO : v;
    }

    private ContractResponse toResponse(Contract c) {
        var items = itemRepo.findByContractId(c.getId()).stream()
                .map(it -> ContractResponse.ItemView.builder()
                        .itemName(it.getItemName())
                        .qty(it.getQty())
                        .unitPrice(it.getUnitPrice())
                        .amount(it.getAmount())
                        .build())
                .collect(Collectors.toList());

        return ContractResponse.builder()
                .id(c.getId())
                .code(c.getCode())
                .orderId(c.getOrderId())
                .buyerId(c.getBuyerId())
                .sellerDealerId(c.getSellerDealerId())
                .vehicleId(c.getVehicleId())
                .subtotal(c.getSubtotal())
                .discount(c.getDiscount())
                .vat(c.getVat())
                .total(c.getTotal())
                .deposit(c.getDeposit())
                .paymentMethod(c.getPaymentMethod())
                .status(c.getStatus())
                .pdfUrl(c.getPdfUrl())
                .notes(c.getNotes())
                .signedAt(c.getSignedAt())
                .items(items)
                .build();
    }
}
