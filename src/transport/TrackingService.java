package transport;

import entity.Delivery;

public class TrackingService {

    private DeliveryRepository repository = new DeliveryRepository();

    // Track Delivery
    public void trackDelivery(String deliveryId) {

        Delivery delivery = repository.findDeliveryById(deliveryId);

        if (delivery != null) {

            System.out.println("\n========== DELIVERY TRACKING ==========");
            System.out.println(delivery);

        } else {

            System.out.println("Delivery Not Found.");

        }

    }

    // Update Delivery Status
    public void updateTracking(String deliveryId,
                               String status) {

        if (repository.updateDeliveryStatus(deliveryId, status)) {

            System.out.println("Tracking Updated Successfully.");

        } else {

            System.out.println("Delivery Not Found.");

        }

    }

}