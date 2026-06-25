package main;

import java.util.Scanner;

import analytics.AnalyticsManager;
import billing.BillingManager;
import crop.CropInventoryManager;
import login.LoginManager;
import priority.PriorityDeliveryManager;
import reports.ReportGenerator;
import supplychain.SupplyChainManager;
import transport.DeliveryManager;
import transport.VehicleManager;
import utils.MenuUtil;
import warehouse.WarehouseManager;
import farmer.FarmerManager;

public class AgroChainApp {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        LoginManager loginManager = new LoginManager();

        FarmerManager farmerManager = new FarmerManager();
        CropInventoryManager cropManager = new CropInventoryManager();
        WarehouseManager warehouseManager = new WarehouseManager();

        DeliveryManager deliveryManager = new DeliveryManager();
        VehicleManager vehicleManager = new VehicleManager();

        SupplyChainManager supplyChainManager = new SupplyChainManager();
        AnalyticsManager analyticsManager = new AnalyticsManager();
        BillingManager billingManager = new BillingManager();
        PriorityDeliveryManager priorityManager =
                new PriorityDeliveryManager();

        ReportGenerator reportGenerator = new ReportGenerator();

        if (!loginManager.login()) {

            System.out.println("Login Failed.");
            return;

        }

        int choice;

        do {

            MenuUtil.displayMainMenu();

            System.out.print("Enter Choice : ");

            choice = scanner.nextInt();

            switch (choice) {

            case 1:

                farmerManager.farmerMenu();

                break;

            case 2:

                cropManager.cropMenu();

                break;

            case 3:

                warehouseManager.warehouseMenu();

                break;

            case 4:

                deliveryManager.deliveryMenu();

                break;

            case 5:

                supplyChainManager.supplyChainMenu();

                break;

            case 6:

                analyticsManager.analyticsMenu();

                break;

            case 7:

                billingManager.billingMenu();

                break;

            case 8:

                priorityManager.priorityMenu();

                break;

            case 9:

                dsaMenu(scanner);

                break;

            case 10:

                reportGenerator.reportMenu();

                break;

            case 11:

                System.out.println("Thank You For Using AGROCHAIN.");

                break;

            default:

                System.out.println("Invalid Choice.");

            }

        } while (choice != 11);

        scanner.close();

    }

    public static void dsaMenu(Scanner scanner) {

        int choice;

        do {

            System.out.println("\n========== DSA OPERATIONS ==========");
            System.out.println("1. Searching");
            System.out.println("2. Sorting");
            System.out.println("3. Trees");
            System.out.println("4. Graph");
            System.out.println("5. Segment Tree");
            System.out.println("6. Fenwick Tree");
            System.out.println("7. Greedy Algorithm");
            System.out.println("8. Dynamic Programming");
            System.out.println("9. Back");

            System.out.print("Enter Choice : ");

            choice = scanner.nextInt();

            switch (choice) {

            case 1:

                System.out.println("Searching Module Selected.");

                break;

            case 2:

                System.out.println("Sorting Module Selected.");

                break;

            case 3:

                System.out.println("Trees Module Selected.");

                break;

            case 4:

                System.out.println("Graph Module Selected.");

                break;

            case 5:

                System.out.println("Segment Tree Selected.");

                break;

            case 6:

                System.out.println("Fenwick Tree Selected.");

                break;

            case 7:

                System.out.println("Greedy Algorithm Selected.");

                break;

            case 8:

                System.out.println("Dynamic Programming Selected.");

                break;

            case 9:

                break;

            default:

                System.out.println("Invalid Choice.");

            }

        } while (choice != 9);

    }

}