package farmer;

import java.util.Scanner;

import entity.Farmer;

public class FarmerManager {

    private Scanner scanner = new Scanner(System.in);

    private FarmerService service = new FarmerService();

    public void farmerMenu() {

        int choice;

        do {

            System.out.println("\n========== FARMER MANAGEMENT ==========");
            System.out.println("1. Register Farmer");
            System.out.println("2. Search Farmer");
            System.out.println("3. Update Farmer");
            System.out.println("4. Delete Farmer");
            System.out.println("5. Display All Farmers");
            System.out.println("6. Back");
            System.out.print("Enter Choice : ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

            case 1:

                System.out.print("Enter Farmer Name : ");
                String name = scanner.nextLine();

                System.out.print("Enter Village : ");
                String village = scanner.nextLine();

                System.out.print("Enter Phone : ");
                String phone = scanner.nextLine();

                service.registerFarmer(name, village, phone);

                break;

            case 2:

                System.out.print("Enter Farmer ID : ");

                Farmer farmer =
                        service.searchFarmer(scanner.nextLine());

                if (farmer != null) {

                    System.out.println(farmer);

                } else {

                    System.out.println("Farmer Not Found.");
                }

                break;

            case 3:

                System.out.print("Enter Farmer ID : ");
                String id = scanner.nextLine();

                System.out.print("New Village : ");
                String newVillage = scanner.nextLine();

                System.out.print("New Phone : ");
                String newPhone = scanner.nextLine();

                if (service.updateFarmer(id, newVillage, newPhone)) {

                    System.out.println("Farmer Updated Successfully.");

                } else {

                    System.out.println("Farmer Not Found.");
                }

                break;

            case 4:

                System.out.print("Enter Farmer ID : ");

                if (service.deleteFarmer(scanner.nextLine())) {

                    System.out.println("Farmer Deleted Successfully.");

                } else {

                    System.out.println("Farmer Not Found.");
                }

                break;

            case 5:

                service.displayFarmers();

                break;

            case 6:

                System.out.println("Returning to Main Menu...");

                break;

            default:

                System.out.println("Invalid Choice.");
            }

        } while (choice != 6);
    }
}