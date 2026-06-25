package crop;

import java.util.Scanner;

import entity.Crop;

public class CropInventoryManager {

    private Scanner scanner = new Scanner(System.in);

    private CropService service = new CropService();

    public void cropMenu() {

        int choice;

        do {

            System.out.println("\n========== CROP INVENTORY ==========");
            System.out.println("1. Add Crop");
            System.out.println("2. Search Crop");
            System.out.println("3. Update Crop");
            System.out.println("4. Delete Crop");
            System.out.println("5. Display All Crops");
            System.out.println("6. Back");
            System.out.print("Enter Choice : ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

            case 1:

                System.out.print("Enter Crop Name : ");
                String cropName = scanner.nextLine();

                System.out.print("Enter Quantity : ");
                int quantity = scanner.nextInt();

                System.out.print("Enter Price : ");
                double price = scanner.nextDouble();

                service.addCrop(cropName, quantity, price);

                break;

            case 2:

                scanner.nextLine();

                System.out.print("Enter Batch ID : ");
                Crop crop = service.searchCrop(scanner.nextLine());

                if (crop != null) {

                    System.out.println(crop);

                } else {

                    System.out.println("Crop Not Found.");

                }

                break;

            case 3:

                scanner.nextLine();

                System.out.print("Enter Batch ID : ");
                String batchId = scanner.nextLine();

                System.out.print("Enter New Quantity : ");
                quantity = scanner.nextInt();

                System.out.print("Enter New Price : ");
                price = scanner.nextDouble();

                if (service.updateCrop(batchId, quantity, price)) {

                    System.out.println("Crop Updated Successfully.");

                } else {

                    System.out.println("Crop Not Found.");

                }

                break;

            case 4:

                scanner.nextLine();

                System.out.print("Enter Batch ID : ");

                if (service.deleteCrop(scanner.nextLine())) {

                    System.out.println("Crop Deleted Successfully.");

                } else {

                    System.out.println("Crop Not Found.");

                }

                break;

            case 5:

                service.displayCrops();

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