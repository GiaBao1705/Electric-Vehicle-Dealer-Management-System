package org.evm.domain.dto.response;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;
import lombok.*;
import org.evm.domain.constant.ContractStatus;
import org.evm.domain.constant.PaymentMethod;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ContractResponse {
    private UUID id;
    private String code;
    private UUID orderId;
    private UUID buyerId;
    private UUID sellerDealerId;
    private UUID vehicleId;
    private BigDecimal subtotal;
    private BigDecimal discount;
    private BigDecimal vat;
    private BigDecimal total;
    private BigDecimal deposit;
    private PaymentMethod paymentMethod;
    private ContractStatus status;
    private String pdfUrl;
    private String notes;
    private Instant signedAt;
    private List<ItemView> items;

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class ItemView {
        private String itemName;
        private Integer qty;
        private BigDecimal unitPrice;
        private BigDecimal amount;
    }
}
