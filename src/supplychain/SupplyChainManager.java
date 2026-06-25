package supplychain;

import java.util.Scanner;

import entity.NetworkNode;

public class SupplyChainManager {

    private Scanner scanner = new Scanner(System.in);

    private SupplyChainService service =
            new SupplyChainService();

    private NetworkBuilder builder =
            new NetworkBuilder();

    private DistributionHub hub =
            new DistributionHub();

    private CostOptimizer optimizer =
            new CostOptimizer();

    public void supplyChainMenu() {

        int choice;

        do {

            System.out.println("\n========== SUPPLY CHAIN ==========");
            System.out.println("1. Add Network Node");
            System.out.println("2. Search Node");
            System.out.println("3. Delete Node");
            System.out.println("4. Display Nodes");
            System.out.println("5. Create Network");
            System.out.println("6. Connect Nodes");
            System.out.println("7. Find Distribution Hub");
            System.out.println("8. Optimize Cost");
            System.out.println("9. Back");
            System.out.print("Enter Choice : ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

            case 1:

                System.out.print("Node ID : ");
                String id = scanner.nextLine();

                System.out.print("Node Name : ");
                String name = scanner.nextLine();

                System.out.print("Node Type : ");
                String type = scanner.nextLine();

                service.addNode(id, name, type);

                break;

            case 2:

                System.out.print("Enter Node ID : ");

                NetworkNode node =
                        service.searchNode(scanner.nextLine());

                if (node != null) {

                    System.out.println(node);

                } else {

                    System.out.println("Node Not Found.");

                }

                break;

            case 3:

                System.out.print("Enter Node ID : ");

                if (service.deleteNode(scanner.nextLine())) {

                    System.out.println("Node Deleted.");

                } else {

                    System.out.println("Node Not Found.");

                }

                break;

            case 4:

                service.displayNodes();

                break;

            case 5:

                builder.createNetwork();

                break;

            case 6:

                System.out.print("Source Node : ");
                String source = scanner.nextLine();

                System.out.print("Destination Node : ");
                String destination = scanner.nextLine();

                builder.connectNodes(source, destination);

                break;

            case 7:

                hub.findBestHub();

                break;

            case 8:

                optimizer.optimizeCost();

                break;

            case 9:

                System.out.println("Returning...");

                break;

            default:

                System.out.println("Invalid Choice.");

            }

        } while (choice != 9);

    }

}