package reports;

import priority.PriorityRepository;
import entity.Delivery;

public class PriorityReport {

    public void generateReport() {

        PriorityRepository repository = new PriorityRepository();

        System.out.println("\n========== PRIORITY REPORT ==========");

        if (repository.getPriorityDeliveries().isEmpty()) {

            System.out.println("No Priority Deliveries.");

            return;
        }

        for (Delivery delivery : repository.getPriorityDeliveries()) {

            System.out.println("--------------------------------");
            System.out.println(delivery);

        }

    }

}