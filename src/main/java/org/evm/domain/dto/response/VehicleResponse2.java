package org.evm.domain.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.evm.domain.constant.VehicleColor;
import org.evm.domain.constant.VehicleVersion;

import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VehicleResponse2 {
    private UUID modelId;
    private String modelName;
    private VehicleColor color;
    private VehicleVersion version;
    private Long count;
    private String code;

    public VehicleResponse2(UUID modelId, String modelName, VehicleColor color, VehicleVersion version, Long count) {
        this.modelId = modelId;
        this.modelName = modelName;
        this.color = color;
        this.version = version;
        this.count = count;


        this.code = modelName.substring(0, Math.min(modelName.length(), 3)).toUpperCase()
                + "-" + color.name().toUpperCase()
                + "-" + version.name().toUpperCase();
    }
}
