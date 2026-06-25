package warehouse;

import entity.Warehouse;
import utils.IDGenerator;

public class WarehouseService {

    private WarehouseRepository repository = new WarehouseRepository();

    // Add Warehouse
    public void addWarehouse(String location,
                             int capacity,
                             int availableSpace) {

        String warehouseId = IDGenerator.generateWarehouseId();

        Warehouse warehouse =
                new Warehouse(warehouseId,
                              location,
                              capacity,
                              availableSpace);

        repository.addWarehouse(warehouse);

        System.out.println("\nWarehouse Added Successfully.");
        System.out.println("Generated Warehouse ID : " + warehouseId);
    }

    // Search Warehouse
    public Warehouse searchWarehouse(String warehouseId) {

        return repository.findWarehouseById(warehouseId);

    }

    // Update Warehouse
    public boolean updateWarehouse(String warehouseId,
                                   String location,
                                   int capacity,
                                   int availableSpace) {

        return repository.updateWarehouse(warehouseId,
                                          location,
                                          capacity,
                                          availableSpace);

    }

    // Delete Warehouse
    public boolean deleteWarehouse(String warehouseId) {

        return repository.deleteWarehouse(warehouseId);

    }

    // Display Warehouses
    public void displayWarehouses() {

        if (repository.getAllWarehouses().isEmpty()) {

            System.out.println("\nNo Warehouses Available.");
            return;

        }

        for (Warehouse warehouse : repository.getAllWarehouses()) {

            System.out.println("--------------------------------");
            System.out.println(warehouse);

        }

    }

}