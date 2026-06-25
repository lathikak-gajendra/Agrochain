package greedy;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class GreedyAlgorithm {

    // Inner class representing a delivery task
    static class DeliveryTask {

        private String deliveryId;
        private int deliveryTime;

        public DeliveryTask(String deliveryId, int deliveryTime) {
            this.deliveryId = deliveryId;
            this.deliveryTime = deliveryTime;
        }

        public String getDeliveryId() {
            return deliveryId;
        }

        public int getDeliveryTime() {
            return deliveryTime;
        }

        @Override
        public String toString() {
            return "Delivery ID : " + deliveryId +
                   " | Time : " + deliveryTime + " hrs";
        }
    }

    // Greedy Scheduling
    public void scheduleDeliveries(ArrayList<DeliveryTask> tasks) {

        Collections.sort(tasks, Comparator.comparingInt(DeliveryTask::getDeliveryTime));

        System.out.println("\n========== GREEDY DELIVERY SCHEDULE ==========");

        for (DeliveryTask task : tasks) {
            System.out.println(task);
        }
    }

    // Demo Method
    public void demo() {

        ArrayList<DeliveryTask> tasks = new ArrayList<>();

        tasks.add(new DeliveryTask("DEL101", 6));
        tasks.add(new DeliveryTask("DEL102", 2));
        tasks.add(new DeliveryTask("DEL103", 4));
        tasks.add(new DeliveryTask("DEL104", 1));
        tasks.add(new DeliveryTask("DEL105", 3));

        scheduleDeliveries(tasks);
    }
}