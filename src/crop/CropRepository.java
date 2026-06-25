package crop;

import java.util.ArrayList;

import entity.Crop;

public class CropRepository {

    // Add Crop
    public void addCrop(Crop crop) {
        CropStorage.crops.add(crop);
    }

    // Get All Crops
    public ArrayList<Crop> getAllCrops() {
        return CropStorage.crops;
    }

    // Search Crop by Batch ID
    public Crop findCropByBatchId(String batchId) {

        for (Crop crop : CropStorage.crops) {

            if (crop.getBatchId().equalsIgnoreCase(batchId)) {
                return crop;
            }

        }

        return null;
    }

    // Update Crop
    public boolean updateCrop(String batchId, int quantity, double price) {

        Crop crop = findCropByBatchId(batchId);

        if (crop != null) {

            crop.setQuantity(quantity);
            crop.setPrice(price);

            return true;
        }

        return false;
    }

    // Delete Crop
    public boolean deleteCrop(String batchId) {

        Crop crop = findCropByBatchId(batchId);

        if (crop != null) {

            CropStorage.crops.remove(crop);

            return true;
        }

        return false;
    }

}