package transport;

import java.util.ArrayList;

import entity.Delivery;

public class DeliveryRepository {

    // Add Delivery
    public void addDelivery(Delivery delivery) {

        DeliveryStorage.deliveries.add(delivery);

    }

    // Get All Deliveries
    public ArrayList<Delivery> getAllDeliveries() {

        return DeliveryStorage.deliveries;

    }

    // Search Delivery
    public Delivery findDeliveryById(String deliveryId) {

        for (Delivery delivery : DeliveryStorage.deliveries) {

            if (delivery.getDeliveryId().equalsIgnoreCase(deliveryId)) {

                return delivery;

            }

        }

        return null;

    }

    // Update Delivery Status
    public boolean updateDeliveryStatus(String deliveryId,
                                        String status) {

        Delivery delivery = findDeliveryById(deliveryId);

        if (delivery != null) {

            delivery.setStatus(status);

            return true;

        }

        return false;

    }

    // Delete Delivery
    public boolean deleteDelivery(String deliveryId) {

        Delivery delivery = findDeliveryById(deliveryId);

        if (delivery != null) {

            DeliveryStorage.deliveries.remove(delivery);

            return true;

        }

        return false;

    }

}