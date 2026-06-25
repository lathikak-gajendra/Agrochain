package priority;

import java.util.ArrayList;

import entity.Delivery;

public class DeliveryRanker {

    public void displayRanking(ArrayList<Delivery> deliveries) {

        System.out.println("\n========== DELIVERY PRIORITY ==========");

        int rank = 1;

        for (Delivery delivery : deliveries) {

            System.out.println(rank + ". "
                    + delivery.getDeliveryId()
                    + "  Status : "
                    + delivery.getStatus());

            rank++;

        }

    }

}