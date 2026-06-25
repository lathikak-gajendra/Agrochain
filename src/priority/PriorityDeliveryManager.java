package priority;

import java.util.Scanner;

import entity.Delivery;

public class PriorityDeliveryManager {

    private Scanner scanner = new Scanner(System.in);

    private PriorityService service =
            new PriorityService();

    private PriorityRepository repository =
            new PriorityRepository();

    private DeliveryRanker ranker =
            new DeliveryRanker();

    private UrgentDeliveryProcessor processor =
            new UrgentDeliveryProcessor();

    public void priorityMenu() {

        int choice;

        do {

            System.out.println("\n========== PRIORITY DELIVERY ==========");
            System.out.println("1. Assign Priority");
            System.out.println("2. Display Priority Deliveries");
            System.out.println("3. Rank Deliveries");
            System.out.println("4. Process Urgent Delivery");
            System.out.println("5. Back");
            System.out.print("Enter Choice : ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

            case 1:

                System.out.print("Delivery ID : ");

                service.assignPriority(scanner.nextLine());

                break;

            case 2:

                service.displayPriorityDeliveries();

                break;

            case 3:

                ranker.displayRanking(
                        repository.getPriorityDeliveries());

                break;

            case 4:

                System.out.print("Delivery ID : ");

                Delivery delivery =
                        repository.findDelivery(scanner.nextLine());

                processor.processUrgentDelivery(delivery);

                break;

            case 5:

                System.out.println("Returning...");

                break;

            default:

                System.out.println("Invalid Choice.");

            }

        } while (choice != 5);

    }

}