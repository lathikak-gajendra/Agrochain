package analytics;

import crop.CropStorage;
import entity.Crop;

public class ProductionAnalysis {

    public void analyzeProduction() {

        int totalQuantity = 0;

        for (Crop crop : CropStorage.crops) {

            totalQuantity += crop.getQuantity();

        }

        System.out.println("\n========== PRODUCTION ANALYSIS ==========");
        System.out.println("Total Crop Quantity : " + totalQuantity);

    }

}