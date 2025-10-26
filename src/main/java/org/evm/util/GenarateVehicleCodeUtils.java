package org.evm.util;

import org.evm.domain.constant.VehicleColor;
import org.evm.domain.constant.VehicleVersion;

public class GenarateVehicleCodeUtils {
    public static String generateCode(String modelName, VehicleColor color, VehicleVersion version) {
        if (modelName == null || modelName.isBlank()) {
            throw new IllegalArgumentException("Model name cannot be null or empty");
        }
        if (color == null ) {
            throw new IllegalArgumentException("Color cannot be null or empty");
        }
        if (version == null) {
            throw new IllegalArgumentException("Version cannot be null");
        }


        String modelPart = modelName.trim().replaceAll("\\s+", "").toUpperCase();
        modelPart = modelPart.length() > 3 ? modelPart.substring(0, 3) : modelPart;

        String colorPart = color.name().toUpperCase();
        String versionPart = version.name().toUpperCase();

        return modelPart + "-" + colorPart + "-" + versionPart;
    }
}
