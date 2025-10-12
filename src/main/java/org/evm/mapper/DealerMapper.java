package org.evm.mapper;

import org.evm.domain.dto.response.DealerResponse;
import org.evm.domain.entity.Dealer;

public class DealerMapper {
    public static DealerResponse toDto(Dealer dealer) {
        if (dealer == null)
            return null;
        return DealerResponse.builder()
                .id(dealer.getId())
                .name(dealer.getName())
                .phone(dealer.getPhone())
                .email(dealer.getEmail())
                .address(dealer.getAddress())
                .createdAt(dealer.getCreatedAt() != null ? dealer.getCreatedAt().toLocalDateTime() : null)
                .build();
    }
}
