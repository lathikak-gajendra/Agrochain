package analytics;

import entity.Warehouse;
import warehouse.WarehouseStorage;

public class WarehouseAnalysis {

    public void analyzeWarehouse() {

        System.out.println("\n========== WAREHOUSE ANALYSIS ==========");

        for (Warehouse warehouse :
                WarehouseStorage.warehouses) {

            System.out.println(
                    warehouse.getWarehouseId()
                    + " | Available Space : "
                    + warehouse.getAvailableSpace());

        }

    }

}