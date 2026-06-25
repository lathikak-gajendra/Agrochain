package transport;

import java.util.Scanner;

import entity.Vehicle;

public class VehicleManager {

    private Scanner scanner = new Scanner(System.in);
    private VehicleRepository repository = new VehicleRepository();

    public void vehicleMenu() {

        int choice;

        do {

            System.out.println("\n========== VEHICLE MANAGEMENT ==========");
            System.out.println("1. Add Vehicle");
            System.out.println("2. Search Vehicle");
            System.out.println("3. Update Availability");
            System.out.println("4. Delete Vehicle");
            System.out.println("5. Display Vehicles");
            System.out.println("6. Back");
            System.out.print("Enter Choice : ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

            case 1:

                System.out.print("Vehicle ID : ");
                String vehicleId = scanner.nextLine();

                System.out.print("Vehicle Type : ");
                String type = scanner.nextLine();

                System.out.print("Driver Name : ");
                String driver = scanner.nextLine();

                Vehicle vehicle = new Vehicle(vehicleId, type, driver, true);

                repository.addVehicle(vehicle);

                System.out.println("Vehicle Added Successfully.");

                break;

            case 2:

                System.out.print("Vehicle ID : ");

                Vehicle foundVehicle = repository.findVehicleById(scanner.nextLine());

                if (foundVehicle != null) {

                    System.out.println(foundVehicle);

                } else {

                    System.out.println("Vehicle Not Found.");

                }

                break;

            case 3:

                System.out.print("Vehicle ID : ");
                String id = scanner.nextLine();

                System.out.print("Available (true/false) : ");
                boolean available = scanner.nextBoolean();
                scanner.nextLine();

                if (repository.updateVehicleAvailability(id, available)) {

                    System.out.println("Vehicle Updated.");

                } else {

                    System.out.println("Vehicle Not Found.");

                }

                break;

            case 4:

                System.out.print("Vehicle ID : ");

                if (repository.deleteVehicle(scanner.nextLine())) {

                    System.out.println("Vehicle Deleted.");

                } else {

                    System.out.println("Vehicle Not Found.");

                }

                break;

            case 5:

                if (repository.getAllVehicles().isEmpty()) {

                    System.out.println("No Vehicles Available.");

                } else {

                    for (Vehicle v : repository.getAllVehicles()) {

                        System.out.println("--------------------------------");
                        System.out.println(v);

                    }

                }

                break;

            case 6:

                System.out.println("Returning...");
                break;

            default:

                System.out.println("Invalid Choice.");

            }

        } while (choice != 6);

    }

}