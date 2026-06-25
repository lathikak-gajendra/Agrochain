package analytics;

import crop.CropStorage;
import entity.Crop;

public class CropTrendAnalysis {

    public void analyzeCropTrend() {

        System.out.println("\n========== CROP TREND ANALYSIS ==========");

        for (Crop crop : CropStorage.crops) {

            System.out.println(crop.getCropName()
                    + " -> ₹"
                    + crop.getPrice());

        }

    }

}