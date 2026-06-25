package farmer;

import java.util.ArrayList;

import entity.Farmer;

public class FarmerRepository {

    // Add Farmer
    public void addFarmer(Farmer farmer) {
        FarmerStorage.farmers.add(farmer);
    }

    // Get All Farmers
    public ArrayList<Farmer> getAllFarmers() {
        return FarmerStorage.farmers;
    }

    // Search Farmer by ID
    public Farmer findFarmerById(String farmerId) {

        for (Farmer farmer : FarmerStorage.farmers) {

            if (farmer.getFarmerId().equalsIgnoreCase(farmerId)) {
                return farmer;
            }

        }

        return null;
    }

    // Update Farmer
    public boolean updateFarmer(String farmerId, String village, String phone) {

        Farmer farmer = findFarmerById(farmerId);

        if (farmer != null) {

            farmer.setVillage(village);
            farmer.setPhone(phone);

            return true;
        }

        return false;
    }

    // Delete Farmer
    public boolean deleteFarmer(String farmerId) {

        Farmer farmer = findFarmerById(farmerId);

        if (farmer != null) {

            FarmerStorage.farmers.remove(farmer);

            return true;
        }

        return false;
    }

}