package supplychain;

public class NetworkBuilder {

    public void createNetwork() {

        System.out.println("\nSupply Chain Network Created Successfully.");

    }

    public void connectNodes(String source,
                             String destination) {

        System.out.println("Connected "
                + source
                + " --> "
                + destination);

    }

}