package analytics;

public class AnalyticsService {

    private AnalyticsRepository repository =
            new AnalyticsRepository();

    public void displaySummary() {

        System.out.println("\n========== SYSTEM SUMMARY ==========");

        System.out.println("Total Farmers    : "
                + repository.getFarmerCount());

        System.out.println("Total Crops      : "
                + repository.getCropCount());

        System.out.println("Total Warehouses : "
                + repository.getWarehouseCount());

        System.out.println("Total Deliveries : "
                + repository.getDeliveryCount());

    }

}