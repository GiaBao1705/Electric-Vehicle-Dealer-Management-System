package org.evm.service.implement;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.evm.domain.dto.dealer.request.DealerRequest;
import org.evm.domain.dto.dealer.response.DealerResponse;
import org.evm.domain.entity.Dealer;
import org.evm.domain.entity.Manufacturer;
import org.evm.domain.entity.Promotion;
import org.evm.lib.ErrorCode;
import org.evm.lib.base.dto.BaseResponse;
import org.evm.lib.base.exception.BaseException;
import org.evm.mapper.DealerMapper;
import org.evm.repository.DealerRepository;
import org.evm.repository.ManufacturerRepository;
import org.evm.repository.PromotionRepository;
import org.evm.service.DealerService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class DealerServiceImpl implements DealerService {

    private final DealerRepository dealerRepository;
    private final ManufacturerRepository manufacturerRepository;
    private final PromotionRepository promotionRepository;

    @Override
    @Transactional
    public BaseResponse<DealerResponse> create(DealerRequest request) {
        // uniqueness check
        dealerRepository.findByCode(request.getCode()).ifPresent(d -> {
            throw new BaseException(ErrorCode.CONSTRAINT_VIOLATION);
        });
        Manufacturer manufacturer = manufacturerRepository.findById(request.getManufacturerId())
                .orElseThrow(() -> new EntityNotFoundException("Manufacturer not found with id: " + request.getManufacturerId()));
        Promotion promotion = null;
        if (request.getPromotionId() != null) {
            promotion = promotionRepository.findById(request.getPromotionId())
                    .orElseThrow(() -> new EntityNotFoundException("Promotion not found with id: " + request.getPromotionId()));
        }
        Dealer dealer = Dealer.builder()
                .code(request.getCode())
                .name(request.getName())
                .phone(request.getPhone())
                .email(request.getEmail())
                .address(request.getAddress())
                .manufacturer(manufacturer)
                .promotion(promotion)
                .build();
        Dealer saved = dealerRepository.save(dealer);
        return BaseResponse.success("success", DealerMapper.toDto(saved));
    }

    @Override
    public BaseResponse<List<DealerResponse>> findAll() {
        var dealers = dealerRepository.findAll().stream().map(DealerMapper::toDto).toList();
        return BaseResponse.success("success", dealers);
    }

    @Override
    public BaseResponse<DealerResponse> findById(UUID id) {
        Dealer dealer = dealerRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Dealer not found with id: " + id));
        return BaseResponse.success("success", DealerMapper.toDto(dealer));
    }

    @Override
    @Transactional
    public BaseResponse<DealerResponse> update(UUID id, DealerRequest request) {
        Dealer dealer = dealerRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Dealer not found with id: " + id));
        if (!dealer.getCode().equals(request.getCode())) {
            dealerRepository.findByCode(request.getCode()).ifPresent(d -> {
                throw new BaseException(ErrorCode.CONSTRAINT_VIOLATION);
            });
            dealer.setCode(request.getCode());
        }
        dealer.setName(request.getName());
        dealer.setPhone(request.getPhone());
        dealer.setEmail(request.getEmail());
        dealer.setAddress(request.getAddress());
        if (request.getManufacturerId() != null && (dealer.getManufacturer() == null || !dealer.getManufacturer().getId().equals(request.getManufacturerId()))) {
            Manufacturer manufacturer = manufacturerRepository.findById(request.getManufacturerId())
                    .orElseThrow(() -> new EntityNotFoundException("Manufacturer not found with id: " + request.getManufacturerId()));
            dealer.setManufacturer(manufacturer);
        }
        if (request.getPromotionId() != null) {
            Promotion promotion = promotionRepository.findById(request.getPromotionId())
                    .orElseThrow(() -> new EntityNotFoundException("Promotion not found with id: " + request.getPromotionId()));
            dealer.setPromotion(promotion);
        } else {
            dealer.setPromotion(null);
        }
        Dealer updated = dealerRepository.save(dealer);
        return BaseResponse.success("success", DealerMapper.toDto(updated));
    }
}

