package warehouse;

import java.util.ArrayList;

import entity.Warehouse;

public class WarehouseRepository {

    // Add Warehouse
    public void addWarehouse(Warehouse warehouse) {

        WarehouseStorage.warehouses.add(warehouse);

    }

    // Get All Warehouses
    public ArrayList<Warehouse> getAllWarehouses() {

        return WarehouseStorage.warehouses;

    }

    // Search Warehouse
    public Warehouse findWarehouseById(String warehouseId) {

        for (Warehouse warehouse : WarehouseStorage.warehouses) {

            if (warehouse.getWarehouseId().equalsIgnoreCase(warehouseId)) {

                return warehouse;

            }

        }

        return null;
    }

    // Update Warehouse
    public boolean updateWarehouse(String warehouseId,
                                   String location,
                                   int capacity,
                                   int availableSpace) {

        Warehouse warehouse = findWarehouseById(warehouseId);

        if (warehouse != null) {

            warehouse.setLocation(location);
            warehouse.setCapacity(capacity);
            warehouse.setAvailableSpace(availableSpace);

            return true;

        }

        return false;
    }

    // Delete Warehouse
    public boolean deleteWarehouse(String warehouseId) {

        Warehouse warehouse = findWarehouseById(warehouseId);

        if (warehouse != null) {

            WarehouseStorage.warehouses.remove(warehouse);

            return true;

        }

        return false;
    }

}