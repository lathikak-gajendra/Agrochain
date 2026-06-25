package analytics;

import java.util.Scanner;

public class AnalyticsManager {

    private Scanner scanner = new Scanner(System.in);

    private AnalyticsService service =
            new AnalyticsService();

    private ProductionAnalysis production =
            new ProductionAnalysis();

    private DemandAnalysis demand =
            new DemandAnalysis();

    private CropTrendAnalysis trend =
            new CropTrendAnalysis();

    private WarehouseAnalysis warehouse =
            new WarehouseAnalysis();

    private StatisticsGenerator statistics =
            new StatisticsGenerator();

    public void analyticsMenu() {

        int choice;

        do {

            System.out.println("\n========== ANALYTICS ==========");
            System.out.println("1. System Summary");
            System.out.println("2. Production Analysis");
            System.out.println("3. Demand Analysis");
            System.out.println("4. Crop Trend Analysis");
            System.out.println("5. Warehouse Analysis");
            System.out.println("6. Generate Statistics");
            System.out.println("7. Back");
            System.out.print("Enter Choice : ");

            choice = scanner.nextInt();

            switch (choice) {

            case 1:
                service.displaySummary();
                break;

            case 2:
                production.analyzeProduction();
                break;

            case 3:
                demand.analyzeDemand();
                break;

            case 4:
                trend.analyzeCropTrend();
                break;

            case 5:
                warehouse.analyzeWarehouse();
                break;

            case 6:
                statistics.generateStatistics();
                break;

            case 7:
                System.out.println("Returning...");
                break;

            default:
                System.out.println("Invalid Choice.");

            }

        } while (choice != 7);

    }

}