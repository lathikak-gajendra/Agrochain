package priority;

import java.util.ArrayList;

import entity.Delivery;

public class PriorityRepository {

    private static ArrayList<Delivery> priorityDeliveries =
            new ArrayList<>();

    // Add Delivery
    public void addPriorityDelivery(Delivery delivery) {

        priorityDeliveries.add(delivery);

    }

    // Get All Deliveries
    public ArrayList<Delivery> getPriorityDeliveries() {

        return priorityDeliveries;

    }

    // Search Delivery
    public Delivery findDelivery(String deliveryId) {

        for (Delivery delivery : priorityDeliveries) {

            if (delivery.getDeliveryId()
                    .equalsIgnoreCase(deliveryId)) {

                return delivery;

            }

        }

        return null;

    }

}