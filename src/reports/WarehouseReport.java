package reports;

import warehouse.WarehouseStorage;
import entity.Warehouse;

public class WarehouseReport {

    public void generateReport() {

        System.out.println("\n========== WAREHOUSE REPORT ==========");

        if (WarehouseStorage.warehouses.isEmpty()) {

            System.out.println("No Warehouse Records Found.");
            return;

        }

        for (Warehouse warehouse : WarehouseStorage.warehouses) {

            System.out.println("--------------------------------");
            System.out.println(warehouse);

        }

    }

}