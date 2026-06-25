package reports;

import analytics.AnalyticsService;

public class AnalyticsReport {

    public void generateReport() {

        System.out.println("\n========== ANALYTICS REPORT ==========");

        AnalyticsService service = new AnalyticsService();

        service.displaySummary();

    }

}