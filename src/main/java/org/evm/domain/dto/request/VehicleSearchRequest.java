package org.evm.domain.dto.request;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.evm.domain.constant.VehicleColor;
import org.evm.domain.constant.VehicleStatus;
import org.evm.domain.constant.VehicleVersion;

// import java.util.List;
import java.util.UUID;

/**
 * Request DTO cho dynamic search vehicles
 * Tất cả fields đều optional - chỉ filter theo fields không null
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Vehicle search criteria - all fields are optional")
public class VehicleSearchRequest {

    @Parameter(description = "Filter by vehicle model ID")
    private UUID modelId;

    @Parameter(description = "Filter by single vehicle status")
    private VehicleStatus status;

    // @Parameter(
    //     description = "Filter by multiple vehicle statuses (IN clause). You can select multiple values from dropdown.",
    //     array = @io.swagger.v3.oas.annotations.media.ArraySchema(
    //         schema = @Schema(implementation = VehicleStatus.class)
    //     ),
    //     explode = io.swagger.v3.oas.annotations.enums.Explode.TRUE
    // )
    // private List<VehicleStatus> statuses;

    @Parameter(description = "Filter by vehicle color")
    private VehicleColor color;

    @Parameter(description = "Filter by vehicle version (Eco, Plus, Premium)")
    private VehicleVersion version;

    @Parameter(description = "Filter by exact VIN match")
    private String vin;

    @Parameter(description = "Filter by partial VIN match (LIKE search)")
    private String vinContains;

    @Parameter(description = "Filter by minimum range in kilometers")
    private Integer minRangeKm;

    @Parameter(description = "Filter by dealer ID")
    private UUID dealerId;

    @Parameter(description = "Filter by manufacturer name (case-insensitive)")
    private String manufacturerName;
}
