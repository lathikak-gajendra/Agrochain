package reports;

import farmer.FarmerStorage;
import entity.Farmer;

public class FarmerReport {

    public void generateReport() {

        System.out.println("\n========== FARMER REPORT ==========");

        if (FarmerStorage.farmers.isEmpty()) {

            System.out.println("No Farmer Records Found.");
            return;

        }

        for (Farmer farmer : FarmerStorage.farmers) {

            System.out.println("--------------------------------");
            System.out.println(farmer);

        }

    }

}