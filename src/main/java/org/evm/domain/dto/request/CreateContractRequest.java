package org.evm.domain.dto.request;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import lombok.*;
import org.evm.domain.constant.PaymentMethod;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateContractRequest {
    private UUID orderId;
    private UUID buyerId;
    private UUID sellerDealerId;
    private UUID vehicleId;
    private PaymentMethod paymentMethod;
    private BigDecimal deposit;
    private BigDecimal discount;
    private BigDecimal vat; // default 10 nếu null
    private List<ExtraItem> extraItems;
    private String notes;

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class ExtraItem {
        private String itemName;
        private Integer qty;
        private BigDecimal unitPrice;
    }
}
