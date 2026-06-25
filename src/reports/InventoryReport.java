package reports;

import crop.CropStorage;
import entity.Crop;

public class InventoryReport {

    public void generateReport() {

        System.out.println("\n========== INVENTORY REPORT ==========");

        if (CropStorage.crops.isEmpty()) {

            System.out.println("No Crop Records Found.");
            return;

        }

        for (Crop crop : CropStorage.crops) {

            System.out.println("--------------------------------");
            System.out.println(crop);

        }

    }

}