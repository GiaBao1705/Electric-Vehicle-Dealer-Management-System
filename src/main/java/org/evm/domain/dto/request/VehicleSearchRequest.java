package org.evm.domain.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.evm.domain.constant.VehicleColor;
import org.evm.domain.constant.VehicleStatus;
import org.evm.domain.constant.VehicleVersion;

import java.util.List;
import java.util.UUID;

/**
 * Request DTO cho dynamic search vehicles
 * Tất cả fields đều optional - chỉ filter theo fields không null
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VehicleSearchRequest {
    
    private UUID modelId;
    
    private VehicleStatus status;
    
    private List<VehicleStatus> statuses; // Multiple statuses (IN clause)
    
    private VehicleColor color;
    
    private VehicleVersion version;
    
    private String vin; // Exact match
    
    private String vinContains; // Partial match (LIKE)
    
    private Integer minRangeKm;
    
    private UUID dealerId;
    
    private String manufacturerName;
}
