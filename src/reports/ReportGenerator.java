package reports;

import java.util.Scanner;

public class ReportGenerator {

    private Scanner scanner = new Scanner(System.in);

    private FarmerReport farmerReport = new FarmerReport();
    private InventoryReport inventoryReport = new InventoryReport();
    private WarehouseReport warehouseReport = new WarehouseReport();
    private DeliveryReport deliveryReport = new DeliveryReport();
    private BillingReport billingReport = new BillingReport();
    private AnalyticsReport analyticsReport = new AnalyticsReport();
    private PriorityReport priorityReport = new PriorityReport();
    private NetworkReport networkReport = new NetworkReport();

    public void reportMenu() {

        int choice;

        do {

            System.out.println("\n========== REPORT GENERATION ==========");
            System.out.println("1. Farmer Report");
            System.out.println("2. Inventory Report");
            System.out.println("3. Warehouse Report");
            System.out.println("4. Delivery Report");
            System.out.println("5. Billing Report");
            System.out.println("6. Analytics Report");
            System.out.println("7. Priority Report");
            System.out.println("8. Network Report");
            System.out.println("9. Back");
            System.out.print("Enter Choice : ");

            choice = scanner.nextInt();

            switch (choice) {

            case 1:
                farmerReport.generateReport();
                break;

            case 2:
                inventoryReport.generateReport();
                break;

            case 3:
                warehouseReport.generateReport();
                break;

            case 4:
                deliveryReport.generateReport();
                break;

            case 5:
                billingReport.generateReport();
                break;

            case 6:
                analyticsReport.generateReport();
                break;

            case 7:
                priorityReport.generateReport();
                break;

            case 8:
                networkReport.generateReport();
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