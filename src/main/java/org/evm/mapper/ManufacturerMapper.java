package org.evm.mapper;

import org.evm.domain.dto.response.ManufacturerResponse;
import org.evm.domain.entity.Manufacturer;

public class ManufacturerMapper {
    public static ManufacturerResponse toDto(Manufacturer m) {
        if (m == null) return null;
        ManufacturerResponse r = new ManufacturerResponse();
        // ManufacturerResponse uses public fields, assign directly
        r.id = m.getId();
        r.code = m.getCode();
        r.name = m.getName();
        r.country = m.getCountry();
        r.active = m.isActive();
        r.dealerCount = m.getDealers() != null ? m.getDealers().size() : 0;
        return r;
    }
}
