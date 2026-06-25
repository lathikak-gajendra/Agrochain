package warehouse;

import java.util.Scanner;

import entity.Warehouse;

public class WarehouseManager {

    private Scanner scanner = new Scanner(System.in);

    private WarehouseService service = new WarehouseService();

    public void warehouseMenu() {

        int choice;

        do {

            System.out.println("\n========== WAREHOUSE MANAGEMENT ==========");
            System.out.println("1. Add Warehouse");
            System.out.println("2. Search Warehouse");
            System.out.println("3. Update Warehouse");
            System.out.println("4. Delete Warehouse");
            System.out.println("5. Display Warehouses");
            System.out.println("6. Back");
            System.out.print("Enter Choice : ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

            case 1:

                System.out.print("Enter Location : ");
                String location = scanner.nextLine();

                System.out.print("Enter Capacity : ");
                int capacity = scanner.nextInt();

                System.out.print("Enter Available Space : ");
                int space = scanner.nextInt();

                service.addWarehouse(location, capacity, space);

                break;

            case 2:

                scanner.nextLine();

                System.out.print("Enter Warehouse ID : ");

                Warehouse warehouse =
                        service.searchWarehouse(scanner.nextLine());

                if (warehouse != null) {

                    System.out.println(warehouse);

                } else {

                    System.out.println("Warehouse Not Found.");

                }

                break;

            case 3:

                scanner.nextLine();

                System.out.print("Warehouse ID : ");
                String id = scanner.nextLine();

                System.out.print("New Location : ");
                location = scanner.nextLine();

                System.out.print("New Capacity : ");
                capacity = scanner.nextInt();

                System.out.print("New Available Space : ");
                space = scanner.nextInt();

                if (service.updateWarehouse(id,
                        location,
                        capacity,
                        space)) {

                    System.out.println("Warehouse Updated.");

                } else {

                    System.out.println("Warehouse Not Found.");

                }

                break;

            case 4:

                scanner.nextLine();

                System.out.print("Warehouse ID : ");

                if (service.deleteWarehouse(scanner.nextLine())) {

                    System.out.println("Warehouse Deleted.");

                } else {

                    System.out.println("Warehouse Not Found.");

                }

                break;

            case 5:

                service.displayWarehouses();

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