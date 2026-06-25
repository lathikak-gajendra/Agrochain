package priority;

import entity.Delivery;

public class UrgentDeliveryProcessor {

    public void processUrgentDelivery(Delivery delivery) {

        if (delivery != null) {

            System.out.println("\nUrgent Delivery Processing...");

            System.out.println(delivery);

            delivery.setStatus("In Transit");

            System.out.println("Delivery Sent Successfully.");

        }
        else {

            System.out.println("Delivery Not Found.");

        }

    }

}