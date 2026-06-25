package transport;

import java.util.Scanner;

import entity.Delivery;

public class DeliveryManager {

    private Scanner scanner = new Scanner(System.in);

    private DeliveryService service = new DeliveryService();

    private TrackingService tracking = new TrackingService();

    private RoutePlanner planner = new RoutePlanner();

    public void deliveryMenu() {

        int choice;

        do {

            System.out.println("\n========== DELIVERY MANAGEMENT ==========");
            System.out.println("1. Schedule Delivery");
            System.out.println("2. Search Delivery");
            System.out.println("3. Update Delivery Status");
            System.out.println("4. Delete Delivery");
            System.out.println("5. Display Deliveries");
            System.out.println("6. Plan Route");
            System.out.println("7. Track Delivery");
            System.out.println("8. Back");
            System.out.print("Enter Choice : ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

            case 1:

                System.out.print("Enter Source : ");
                String source = scanner.nextLine();

                System.out.print("Enter Destination : ");
                String destination = scanner.nextLine();

                service.addDelivery(source,
                                    destination,
                                    "Scheduled");

                break;

            case 2:

                System.out.print("Enter Delivery ID : ");

                Delivery delivery =
                        service.searchDelivery(scanner.nextLine());

                if (delivery != null) {

                    System.out.println(delivery);

                } else {

                    System.out.println("Delivery Not Found.");

                }

                break;

            case 3:

                System.out.print("Enter Delivery ID : ");
                String id = scanner.nextLine();

                System.out.print("Enter New Status : ");
                String status = scanner.nextLine();

                tracking.updateTracking(id, status);

                break;

            case 4:

                System.out.print("Enter Delivery ID : ");

                if (service.deleteDelivery(scanner.nextLine())) {

                    System.out.println("Delivery Deleted.");

                } else {

                    System.out.println("Delivery Not Found.");

                }

                break;

            case 5:

                service.displayDeliveries();

                break;

            case 6:

                System.out.print("Enter Source : ");
                source = scanner.nextLine();

                System.out.print("Enter Destination : ");
                destination = scanner.nextLine();

                planner.findBestRoute(source,
                                      destination);

                break;

            case 7:

                System.out.print("Enter Delivery ID : ");

                tracking.trackDelivery(scanner.nextLine());

                break;

            case 8:

                System.out.println("Returning to Main Menu...");

                break;

            default:

                System.out.println("Invalid Choice.");

            }

        } while (choice != 8);

    }

}