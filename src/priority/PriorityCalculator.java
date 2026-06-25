package priority;

import entity.Delivery;

public class PriorityCalculator {

    public String calculatePriority(Delivery delivery) {

        if (delivery == null) {

            return "Unknown";

        }

        if (delivery.getStatus()
                .equalsIgnoreCase("Urgent")) {

            return "HIGH";

        }

        if (delivery.getStatus()
                .equalsIgnoreCase("Scheduled")) {

            return "MEDIUM";

        }

        return "LOW";

    }

}