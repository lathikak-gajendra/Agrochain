package farmer;

import entity.Farmer;
import utils.IDGenerator;

public class FarmerService {

    public void registerFarmer(String name, String village, String phone) {

        String farmerId = IDGenerator.generateFarmerId();

        Farmer farmer = new Farmer(farmerId, name, village, phone);

        FarmerStorage.farmers.add(farmer);

        System.out.println("\nFarmer Registered Successfully.");
        System.out.println("Generated Farmer ID : " + farmerId);
    }

    public Farmer searchFarmer(String farmerId) {

        for (Farmer farmer : FarmerStorage.farmers) {

            if (farmer.getFarmerId().equalsIgnoreCase(farmerId)) {
                return farmer;
            }
        }

        return null;
    }

    public boolean updateFarmer(String farmerId, String village, String phone) {

        Farmer farmer = searchFarmer(farmerId);

        if (farmer != null) {

            farmer.setVillage(village);
            farmer.setPhone(phone);

            return true;
        }

        return false;
    }

    public boolean deleteFarmer(String farmerId) {

        Farmer farmer = searchFarmer(farmerId);

        if (farmer != null) {

            FarmerStorage.farmers.remove(farmer);

            return true;
        }

        return false;
    }

    public void displayFarmers() {

        if (FarmerStorage.farmers.isEmpty()) {

            System.out.println("\nNo Farmers Available.");

            return;
        }

        for (Farmer farmer : FarmerStorage.farmers) {

            System.out.println("--------------------------------");
            System.out.println(farmer);
        }
    }
}