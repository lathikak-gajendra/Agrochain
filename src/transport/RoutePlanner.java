package transport;

public class RoutePlanner {

    // Find Best Route
    public void findBestRoute(String source, String destination) {

        System.out.println("\n========== ROUTE PLANNER ==========");
        System.out.println("Source      : " + source);
        System.out.println("Destination : " + destination);

        // Later this can be replaced with Dijkstra Algorithm
        System.out.println("Best Route : " + source + " -> " + destination);
        System.out.println("Estimated Distance : 120 km");
        System.out.println("Estimated Time : 3 Hours");

    }

}