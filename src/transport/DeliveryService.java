package transport;

import entity.Delivery;
import utils.IDGenerator;

public class DeliveryService {

    private DeliveryRepository repository = new DeliveryRepository();

    // Schedule Delivery
    public void addDelivery(String source,
                            String destination,
                            String status) {

        String deliveryId = IDGenerator.generateDeliveryId();

        Delivery delivery = new Delivery(deliveryId,
                                         source,
                                         destination,
                                         status);

        repository.addDelivery(delivery);

        System.out.println("\nDelivery Scheduled Successfully.");
        System.out.println("Delivery ID : " + deliveryId);
    }

    // Search Delivery
    public Delivery searchDelivery(String deliveryId) {

        return repository.findDeliveryById(deliveryId);

    }

    // Update Delivery Status
    public boolean updateDeliveryStatus(String deliveryId,
                                        String status) {

        return repository.updateDeliveryStatus(deliveryId,
                                               status);

    }

    // Delete Delivery
    public boolean deleteDelivery(String deliveryId) {

        return repository.deleteDelivery(deliveryId);

    }

    // Display Deliveries
    public void displayDeliveries() {

        if (repository.getAllDeliveries().isEmpty()) {

            System.out.println("\nNo Deliveries Available.");

            return;
        }

        for (Delivery delivery : repository.getAllDeliveries()) {

            System.out.println("--------------------------------");
            System.out.println(delivery);

        }

    }

}