# Spring Data JPA Repository Patterns

## So sánh các cách viết Repository trong Spring Boot JPA

### 1. **Method Naming Convention** ⭐ (Đơn giản nhất)

```java
// Repository
List<Vehicle> findByModel_IdAndStatus(UUID modelId, VehicleStatus status);

// Service - Xử lý logic ở Java
List<Vehicle> vehicles = vehicleRepository.findByModel_IdAndStatus(modelId, VehicleStatus.IN_FACTORY);
return groupVehiclesToResponse2(vehicles); // Group by ở Java
```

**Ưu điểm:**
- Không cần viết query thủ công
- Code dễ đọc, dễ hiểu
- Spring tự động generate query
- Phù hợp với query đơn giản

**Nhược điểm:**
- Không support GROUP BY, COUNT, aggregate functions
- Fetch toàn bộ data về rồi mới xử lý ở Java
- Performance kém hơn khi data lớn
- Tên method có thể dài nếu có nhiều điều kiện

**Khi nào dùng:**
- Query đơn giản (find by field, exists, count)
- Data set nhỏ
- Không cần aggregate functions

---

### 2. **JPQL Query** ⭐⭐⭐ (Recommended cho query phức tạp)

```java
@Query("SELECT new org.evm.domain.dto.response.VehicleResponse2(" +
       "v.model.id, v.model.name, v.color, v.version, COUNT(v)) " +
       "FROM Vehicle v " +
       "WHERE v.model.id = :modelId AND v.status = :status " +
       "GROUP BY v.model.id, v.model.name, v.color, v.version")
List<VehicleResponse2> getVehicleCountsByModelIdAndStatus(@Param("modelId") UUID modelId, 
                                                           @Param("status") VehicleStatus status);
```

**Ưu điểm:**
- Support đầy đủ: GROUP BY, COUNT, JOIN, aggregate functions
- Performance tốt - xử lý ở database level
- Type-safe với entities
- Có thể return DTO trực tiếp (như VehicleResponse2)

**Nhược điểm:**
- Phải viết query thủ công
- String-based query, dễ typo
- Cần test kỹ

**Khi nào dùng:**
- Query phức tạp với JOIN, GROUP BY, aggregate
- Cần optimize performance
- Return DTO thay vì Entity

---

### 3. **Native Query** ⭐⭐ (Khi JPQL không đủ)

```java
@Query(value = "SELECT v.model_id, vm.name, v.color, v.version, COUNT(*) as count " +
               "FROM vehicles v " +
               "INNER JOIN vehicle_models vm ON v.model_id = vm.id " +
               "WHERE v.model_id = :modelId AND v.status = :status " +
               "GROUP BY v.model_id, vm.name, v.color, v.version",
       nativeQuery = true)
List<Object[]> getVehicleCountsNative(@Param("modelId") UUID modelId, 
                                      @Param("status") String status);
```

**Ưu điểm:**
- Sử dụng được tất cả features của DB (window functions, CTEs, etc.)
- Performance tối ưu cho query phức tạp
- Linh hoạt nhất

**Nhược điểm:**
- Phụ thuộc vào DB cụ thể (PostgreSQL, MySQL, etc.)
- Không type-safe
- Thường return Object[] - phải map thủ công
- Khó maintain

**Khi nào dùng:**
- Query cực kỳ phức tạp mà JPQL không support
- Cần optimize performance tối đa
- Sử dụng database-specific features

---

### 4. **Specification API** ⭐⭐ (Query động)

```java
// Repository
public interface VehicleRepository extends JpaRepository<Vehicle, UUID>, 
                                           JpaSpecificationExecutor<Vehicle> {
}

// Specification
public class VehicleSpecification {
    public static Specification<Vehicle> hasModelId(UUID modelId) {
        return (root, query, cb) -> cb.equal(root.get("model").get("id"), modelId);
    }
    
    public static Specification<Vehicle> hasStatus(VehicleStatus status) {
        return (root, query, cb) -> cb.equal(root.get("status"), status);
    }
}

// Service
Specification<Vehicle> spec = Specification
    .where(VehicleSpecification.hasModelId(modelId))
    .and(VehicleSpecification.hasStatus(VehicleStatus.IN_FACTORY));
List<Vehicle> vehicles = vehicleRepository.findAll(spec);
```

**Ưu điểm:**
- Query động, linh hoạt
- Type-safe
- Có thể combine nhiều điều kiện
- Reusable specifications

**Nhược điểm:**
- Phức tạp hơn
- Không support GROUP BY trực tiếp
- Boilerplate code nhiều

**Khi nào dùng:**
- Query với nhiều filter options
- Cần build query động dựa vào input
- Advanced search/filtering

---

### 5. **Query by Example** ⭐ (Simple filtering)

```java
Vehicle probe = new Vehicle();
probe.setStatus(VehicleStatus.IN_FACTORY);
VehicleModel model = new VehicleModel();
model.setId(modelId);
probe.setModel(model);

Example<Vehicle> example = Example.of(probe);
List<Vehicle> vehicles = vehicleRepository.findAll(example);
```

**Ưu điểm:**
- Rất đơn giản cho exact matching
- Không cần viết query
- Type-safe

**Nhược điểm:**
- Chỉ support exact match (không có LIKE, >, <, etc.)
- Không support JOIN, GROUP BY
- Không linh hoạt

**Khi nào dùng:**
- Query đơn giản với exact matching
- Prototype nhanh

---

## So sánh Performance

| Cách viết | Performance | Complexity | Flexibility | Recommended |
|-----------|-------------|------------|-------------|-------------|
| Method Naming | ⭐⭐ | ⭐⭐⭐⭐⭐ | ⭐⭐ | Simple queries |
| JPQL Query | ⭐⭐⭐⭐⭐ | ⭐⭐⭐ | ⭐⭐⭐⭐ | **Most cases** ✅ |
| Native Query | ⭐⭐⭐⭐⭐ | ⭐⭐ | ⭐⭐⭐⭐⭐ | Complex queries |
| Specification | ⭐⭐⭐⭐ | ⭐⭐ | ⭐⭐⭐⭐⭐ | Dynamic queries |
| Query by Example | ⭐⭐⭐ | ⭐⭐⭐⭐ | ⭐⭐ | Simple filtering |

---

## Kết luận cho Case của bạn

Với requirement **"count items theo code, status = IN_FACTORY, group by color & version"**:

### ✅ Recommended: **JPQL Query** (Đang dùng)

```java
@Query("SELECT new org.evm.domain.dto.response.VehicleResponse2(" +
       "v.model.id, v.model.name, v.color, v.version, COUNT(v)) " +
       "FROM Vehicle v " +
       "WHERE v.model.id = :modelId AND v.status = :status " +
       "GROUP BY v.model.id, v.model.name, v.color, v.version")
List<VehicleResponse2> getVehicleCountsByModelIdAndStatus(@Param("modelId") UUID modelId, 
                                                           @Param("status") VehicleStatus status);
```

**Lý do:**
- ✅ Support GROUP BY và COUNT
- ✅ Performance tốt (aggregate ở DB)
- ✅ Return DTO trực tiếp
- ✅ Type-safe
- ✅ Dễ test và maintain

### ❌ Không nên dùng Method Naming cho case này

Vì method naming không support GROUP BY/COUNT, phải fetch hết data rồi group ở Java → kém performance.

---

## Tips

1. **Method Naming**: Dùng cho 80% queries đơn giản
2. **JPQL**: Dùng khi cần GROUP BY, JOIN, aggregate
3. **Native Query**: Chỉ khi JPQL không đủ
4. **Specification**: Khi có nhiều filter options động
5. **Query by Example**: Prototype nhanh
