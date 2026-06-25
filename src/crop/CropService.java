package crop;

import entity.Crop;
import utils.IDGenerator;

public class CropService {

    private CropRepository repository = new CropRepository();

    // Register Crop
    public void addCrop(String cropName, int quantity, double price) {

        String batchId = IDGenerator.generateBatchId();

        Crop crop = new Crop(batchId, cropName, quantity, price);

        repository.addCrop(crop);

        System.out.println("\nCrop Added Successfully.");
        System.out.println("Generated Batch ID : " + batchId);
    }

    // Search Crop
    public Crop searchCrop(String batchId) {
        return repository.findCropByBatchId(batchId);
    }

    // Update Crop
    public boolean updateCrop(String batchId, int quantity, double price) {
        return repository.updateCrop(batchId, quantity, price);
    }

    // Delete Crop
    public boolean deleteCrop(String batchId) {
        return repository.deleteCrop(batchId);
    }

    // Display All Crops
    public void displayCrops() {

        if (repository.getAllCrops().isEmpty()) {

            System.out.println("\nNo Crops Available.");
            return;
        }

        for (Crop crop : repository.getAllCrops()) {

            System.out.println("--------------------------------");
            System.out.println(crop);

        }

    }
}