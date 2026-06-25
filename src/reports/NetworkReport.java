package reports;

import supplychain.SupplyChainRepository;
import entity.NetworkNode;

public class NetworkReport {

    public void generateReport() {

        SupplyChainRepository repository =
                new SupplyChainRepository();

        System.out.println("\n========== NETWORK REPORT ==========");

        if (repository.getAllNodes().isEmpty()) {

            System.out.println("No Network Nodes Found.");

            return;
        }

        for (NetworkNode node : repository.getAllNodes()) {

            System.out.println("--------------------------------");
            System.out.println(node);

        }

    }

}