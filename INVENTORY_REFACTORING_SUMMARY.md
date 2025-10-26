# Inventory Refactoring Summary

## Overview
This document summarizes the refactoring of the Inventory system from tracking individual Vehicles to tracking VehicleModels.

## Key Changes Made

### 1. Entity Changes

#### Inventory Entity (`Inventory.java`)
**Changed Fields:**
- Replaced `vehicles` (Vehicle) → `models` (VehicleModel)
- Replaced `quantity` → `qtyOnHand`, `qtyReserved`, `qtyIncoming`
- Removed `minLevel` and `maxLevel` fields

**New Structure:**
```java
@ManyToOne
@JoinColumn(name = ("model_id"))
private VehicleModel models;

@Column(nullable = false)
private int qtyOnHand;

@Column(nullable = false)
private int qtyReserved;

@Column(nullable = false)
private int qtyIncoming;

public int available() {
    return qtyOnHand - qtyReserved;
}
```

#### VehicleModel Entity (`VehicleModel.java`)
**Added Field:**
- `basePrice` (BigDecimal) - Base price for the vehicle model

This is necessary because inventory now tracks models, not individual vehicles with their own prices.

### 2. Repository Changes

#### InventoryRepository (`InventoryRepository.java`)
**Updated Methods:**
- `findByDealerIdAndVehicleModelId` → `findByDealerIdAndModelsId`
- `findByVehicleModelId` → `findByModelsId`

### 3. DTO Changes

#### InventoryResponse (`InventoryResponse.java`)
**Updated Fields:**
- `quantity` → `qtyOnHand`
- Removed `minLevel`, `maxLevel`
- Added `qtyReserved`, `qtyIncoming`, `available`
- `vehicleModelId` (replaces vehicleId)
- Added `vehicleModelName`

**Old Structure:**
```java
private int quantity;
private int minLevel;
private int maxLevel;
private UUID vehicleId;
```

**New Structure:**
```java
private int qtyOnHand;
private int qtyReserved;
private int qtyIncoming;
private int available;
private UUID vehicleModelId;
private String vehicleModelName;
```

#### UpdateInventoryRequest (`UpdateInventoryRequest.java`)
**Updated Fields:**
- Removed `minLevel`, `maxLevel`
- Added `qtyReserved`, `qtyIncoming`

### 4. Mapper Changes

#### InventoryMapper (`InventoryMapper.java`)
**Updated Mappings:**
- Changed from accessing `inventory.getVehicles()` to `inventory.getModels()`
- Updated all field mappings to match new DTO structure
- Added `available()` calculation mapping
- Removed VIN and code mappings (now model-based, not vehicle-based)

### 5. Service Changes

#### InventoryServiceImpl (`InventoryServiceImpl.java`)
**Updated Logic:**
- Changed validation from `findByDealerIdAndVehicleModelId` to `findByDealerIdAndModelsId`
- Added initialization of `qtyReserved` and `qtyIncoming` to 0 on creation
- Updated update logic to handle new quantity fields
- Changed error messages to refer to "vehicle model" instead of "vehicle"

#### OrderServiceImpl (`OrderServiceImpl.java`)
**Updated Logic:**
- Changed price retrieval from `inventory.getModels().getBasePrice()` instead of individual vehicle price
- Updated inventory quantity management:
  - Reduces `qtyOnHand` by order quantity
  - Increases `qtyReserved` by order quantity
- Updated error messages to reference model name instead of VIN

### 6. Test Changes

#### InventoryServiceImplTest (`InventoryServiceImplTest.java`)
**Complete Refactoring:**
- Changed from `Vehicle` and `VehicleRepository` to `VehicleModel` and `VehicleModelRepository`
- Updated all mock data to use `VehicleModel` instead of `Vehicle`
- Changed builder patterns to use new field names (`qtyOnHand`, `qtyReserved`, `qtyIncoming`)
- Updated all test assertions to match new structure
- Changed helper methods from `setVehicleId` to `setVehicleModelId`

#### OrderServiceImplTest (`OrderServiceImplTest.java`)
**Updates:**
- Added `VehicleModel` entity with `basePrice`
- Updated `Inventory` builder to use `models` field instead of `vehicles`
- Updated quantity fields in Inventory builder

## Business Logic Changes

### Inventory Tracking
**Before:**
- Tracked individual vehicles by VIN
- Each vehicle could have its own price
- Simple quantity tracking

**After:**
- Tracks vehicle models (e.g., "Tesla Model 3 2024 Premium")
- Models have base prices
- Advanced quantity tracking with:
  - `qtyOnHand`: Physical stock available
  - `qtyReserved`: Stock reserved for orders
  - `qtyIncoming`: Expected incoming stock
  - `available()`: Calculated as qtyOnHand - qtyReserved

### Order Processing
**Before:**
- Used individual vehicle prices
- Simple quantity deduction

**After:**
- Uses model base price
- Updates both qtyOnHand and qtyReserved when order is created
- Better inventory reservation management

## Migration Considerations

### Database Schema Changes Required
1. Add `base_price` column to `vehicle_models` table
2. Change Inventory foreign key from `vehicles_id` to `model_id`
3. Add `qty_reserved` and `qty_incoming` columns to `inventories` table
4. Rename `quantity` to `qty_on_hand` in `inventories` table
5. Drop `min_level` and `max_level` columns from `inventories` table

### Data Migration Steps
1. Backup existing inventory data
2. For each inventory record:
   - Get the vehicle's model
   - Set model_id to the vehicle's model_id
   - Rename quantity field to qty_on_hand
   - Set qty_reserved and qty_incoming to 0
3. Ensure all vehicle models have base_price set

## Benefits of Refactoring

1. **More Logical Inventory Management**: Dealers track models, not individual VINs
2. **Better Stock Tracking**: Separate tracking of on-hand, reserved, and incoming quantities
3. **Simplified Ordering**: Use model base prices instead of per-vehicle pricing
4. **Reduced Duplication**: Don't need separate inventory entries for each vehicle of the same model
5. **Better Availability Calculation**: Clear distinction between physical stock and available stock

## Files Changed

### Main Code (11 files)
1. `Inventory.java` - Entity refactored
2. `VehicleModel.java` - Added basePrice field
3. `InventoryRepository.java` - Updated method names
4. `InventoryResponse.java` - Updated fields
5. `CreateInventoryRequest.java` - Already correct (modelId)
6. `UpdateInventoryRequest.java` - Updated fields
7. `InventoryMapper.java` - Complete rewrite
8. `InventoryServiceImpl.java` - Updated logic
9. `OrderServiceImpl.java` - Updated pricing and quantity logic

### Tests (2 files)
10. `InventoryServiceImplTest.java` - Complete refactoring
11. `OrderServiceImplTest.java` - Updated to support new structure

## Next Steps

1. **Database Migration**: Create and run migration scripts for schema changes
2. **Data Migration**: Migrate existing inventory data to new structure
3. **Update Documentation**: Update API documentation to reflect new field names
4. **Update Frontend**: Modify any UI that displays inventory information
5. **Testing**: Run full integration tests to ensure everything works correctly
