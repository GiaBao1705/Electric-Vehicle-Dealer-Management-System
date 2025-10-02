package org.evm.mapper;

import org.evm.domain.dto.dealer.response.DealerDto;
import org.evm.domain.entity.Dealer;

public class DealerMapper {
    public static DealerDto toDto(Dealer dealer) {
        if (dealer == null) return null;
        return DealerDto.builder()
                .id(dealer.getId())
                .code(dealer.getCode())
                .name(dealer.getName())
                .phone(dealer.getPhone())
                .email(dealer.getEmail())
                .address(dealer.getAddress())
                .manufacturerId(dealer.getManufacturer() != null ? dealer.getManufacturer().getId() : null)
                .promotionId(dealer.getPromotion() != null ? dealer.getPromotion().getId() : null)
                .build();
    }
}

