package reports;

import transport.DeliveryStorage;
import entity.Delivery;

public class DeliveryReport {

    public void generateReport() {

        System.out.println("\n========== DELIVERY REPORT ==========");

        if (DeliveryStorage.deliveries.isEmpty()) {

            System.out.println("No Delivery Records Found.");
            return;

        }

        for (Delivery delivery : DeliveryStorage.deliveries) {

            System.out.println("--------------------------------");
            System.out.println(delivery);

        }

    }

}