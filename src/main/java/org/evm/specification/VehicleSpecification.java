package org.evm.specification;

import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;
import org.evm.domain.constant.VehicleColor;
import org.evm.domain.constant.VehicleStatus;
import org.evm.domain.constant.VehicleVersion;
import org.evm.domain.entity.Dealer;
import org.evm.domain.entity.Vehicle;
import org.evm.domain.entity.VehicleModel;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Specification cho Vehicle Entity
 * Sử dụng để build query động dựa trên các điều kiện filter
 */
public class VehicleSpecification {

    /**
     * Filter theo model ID
     */
    public static Specification<Vehicle> hasModelId(UUID modelId) {
        return (root, query, criteriaBuilder) -> {
            if (modelId == null) {
                return criteriaBuilder.conjunction(); // true - không filter
            }
            Join<Vehicle, VehicleModel> modelJoin = root.join("model", JoinType.INNER);
            return criteriaBuilder.equal(modelJoin.get("id"), modelId);
        };
    }

    /**
     * Filter theo status
     */
    public static Specification<Vehicle> hasStatus(VehicleStatus status) {
        return (root, query, criteriaBuilder) -> {
            if (status == null) {
                return criteriaBuilder.conjunction();
            }
            return criteriaBuilder.equal(root.get("status"), status);
        };
    }

    /**
     * Filter theo color
     */
    public static Specification<Vehicle> hasColor(VehicleColor color) {
        return (root, query, criteriaBuilder) -> {
            if (color == null) {
                return criteriaBuilder.conjunction();
            }
            return criteriaBuilder.equal(root.get("color"), color);
        };
    }

    /**
     * Filter theo version
     */
    public static Specification<Vehicle> hasVersion(VehicleVersion version) {
        return (root, query, criteriaBuilder) -> {
            if (version == null) {
                return criteriaBuilder.conjunction();
            }
            return criteriaBuilder.equal(root.get("version"), version);
        };
    }

    /**
     * Filter theo dealer ID
     */
    public static Specification<Vehicle> hasDealerId(UUID dealerId) {
        return (root, query, criteriaBuilder) -> {
            if (dealerId == null) {
                return criteriaBuilder.conjunction();
            }
            Join<Vehicle, Dealer> dealerJoin = root.join("currentDealer", JoinType.LEFT);
            return criteriaBuilder.equal(dealerJoin.get("id"), dealerId);
        };
    }

    /**
     * Filter theo VIN (exact match)
     */
    public static Specification<Vehicle> hasVin(String vin) {
        return (root, query, criteriaBuilder) -> {
            if (vin == null || vin.isEmpty()) {
                return criteriaBuilder.conjunction();
            }
            return criteriaBuilder.equal(root.get("vin"), vin);
        };
    }

    /**
     * Filter theo VIN (LIKE - partial match)
     */
    public static Specification<Vehicle> vinContains(String vin) {
        return (root, query, criteriaBuilder) -> {
            if (vin == null || vin.isEmpty()) {
                return criteriaBuilder.conjunction();
            }
            return criteriaBuilder.like(
                    criteriaBuilder.lower(root.get("vin")),
                    "%" + vin.toLowerCase() + "%");
        };
    }

    /**
     * Filter theo range km (greater than or equal)
     */
    public static Specification<Vehicle> hasMinRangeKm(Integer minRangeKm) {
        return (root, query, criteriaBuilder) -> {
            if (minRangeKm == null) {
                return criteriaBuilder.conjunction();
            }
            return criteriaBuilder.greaterThanOrEqualTo(root.get("rangeKm"), minRangeKm);
        };
    }

    /**
     * Filter theo multiple statuses (IN clause)
     */
    public static Specification<Vehicle> hasStatusIn(List<VehicleStatus> statuses) {
        return (root, query, criteriaBuilder) -> {
            if (statuses == null || statuses.isEmpty()) {
                return criteriaBuilder.conjunction();
            }
            return root.get("status").in(statuses);
        };
    }

    /**
     * Filter theo manufacturer name (through model relationship)
     */
    public static Specification<Vehicle> hasManufacturerName(String manufacturerName) {
        return (root, query, criteriaBuilder) -> {
            if (manufacturerName == null || manufacturerName.isEmpty()) {
                return criteriaBuilder.conjunction();
            }
            Join<Vehicle, VehicleModel> modelJoin = root.join("model", JoinType.INNER);
            return criteriaBuilder.equal(
                    criteriaBuilder.lower(modelJoin.get("manufacturer").get("name")),
                    manufacturerName.toLowerCase());
        };
    }

    /**
     * Complex filter: Combine multiple conditions
     * Ví dụ: Tìm vehicles có status IN_STOCK hoặc ALLOCATED, và có range >=
     * minRange
     */
    public static Specification<Vehicle> buildComplexFilter(
            UUID modelId,
            List<VehicleStatus> statuses,
            VehicleColor color,
            VehicleVersion version,
            Integer minRangeKm,
            UUID dealerId) {
        return (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();

            // Filter by model
            if (modelId != null) {
                Join<Vehicle, VehicleModel> modelJoin = root.join("model", JoinType.INNER);
                predicates.add(criteriaBuilder.equal(modelJoin.get("id"), modelId));
            }

            // Filter by statuses (IN clause)
            if (statuses != null && !statuses.isEmpty()) {
                predicates.add(root.get("status").in(statuses));
            }

            // Filter by color
            if (color != null) {
                predicates.add(criteriaBuilder.equal(root.get("color"), color));
            }

            // Filter by version
            if (version != null) {
                predicates.add(criteriaBuilder.equal(root.get("version"), version));
            }

            // Filter by minimum range
            if (minRangeKm != null) {
                predicates.add(criteriaBuilder.greaterThanOrEqualTo(root.get("rangeKm"), minRangeKm));
            }

            // Filter by dealer
            if (dealerId != null) {
                Join<Vehicle, Dealer> dealerJoin = root.join("currentDealer", JoinType.LEFT);
                predicates.add(criteriaBuilder.equal(dealerJoin.get("id"), dealerId));
            }

            // Combine all predicates with AND
            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }
}
