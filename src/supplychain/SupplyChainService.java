package supplychain;

import entity.NetworkNode;

public class SupplyChainService {

    private SupplyChainRepository repository =
            new SupplyChainRepository();

    // Add Node
    public void addNode(String nodeId,
                        String nodeName,
                        String nodeType) {

        NetworkNode node =
                new NetworkNode(nodeId,
                                nodeName,
                                nodeType);

        repository.addNode(node);

        System.out.println("Node Added Successfully.");

    }

    // Search Node
    public NetworkNode searchNode(String nodeId) {

        return repository.findNode(nodeId);

    }

    // Delete Node
    public boolean deleteNode(String nodeId) {

        return repository.deleteNode(nodeId);

    }

    // Display Nodes
    public void displayNodes() {

        if (repository.getAllNodes().isEmpty()) {

            System.out.println("No Network Nodes Available.");

            return;

        }

        for (NetworkNode node :
                repository.getAllNodes()) {

            System.out.println("------------------------------");
            System.out.println(node);

        }

    }

}