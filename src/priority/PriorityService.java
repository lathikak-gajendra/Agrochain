package priority;

import entity.Delivery;
import transport.DeliveryRepository;

public class PriorityService {

    private DeliveryRepository deliveryRepository =
            new DeliveryRepository();

    private PriorityRepository repository =
            new PriorityRepository();

    private PriorityCalculator calculator =
            new PriorityCalculator();

    public void assignPriority(String deliveryId) {

        Delivery delivery =
                deliveryRepository.findDeliveryById(deliveryId);

        if (delivery != null) {

            repository.addPriorityDelivery(delivery);

            String priority =
                    calculator.calculatePriority(delivery);

            System.out.println("Priority Assigned : "
                    + priority);

        }
        else {

            System.out.println("Delivery Not Found.");

        }

    }

    public void displayPriorityDeliveries() {

        if (repository.getPriorityDeliveries().isEmpty()) {

            System.out.println("No Priority Deliveries.");

            return;

        }

        for (Delivery delivery :
                repository.getPriorityDeliveries()) {

            System.out.println(delivery);

        }

    }

}