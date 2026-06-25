package warehouse;

import entity.Warehouse;

public class StorageManager {

    // Allocate Storage Space
    public boolean allocateStorage(Warehouse warehouse, int requiredSpace) {

        if (warehouse.getAvailableSpace() >= requiredSpace) {

            warehouse.setAvailableSpace(
                    warehouse.getAvailableSpace() - requiredSpace);

            return true;

        }

        return false;
    }

    // Release Storage Space
    public void releaseStorage(Warehouse warehouse, int releasedSpace) {

        warehouse.setAvailableSpace(
                warehouse.getAvailableSpace() + releasedSpace);

    }

    // Check Available Space
    public void checkSpace(Warehouse warehouse) {

        System.out.println("\nWarehouse ID : "
                + warehouse.getWarehouseId());

        System.out.println("Available Space : "
                + warehouse.getAvailableSpace());

    }

}