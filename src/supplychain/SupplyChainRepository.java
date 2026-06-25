package supplychain;

import java.util.ArrayList;

import entity.NetworkNode;

public class SupplyChainRepository {

    private static ArrayList<NetworkNode> networkNodes = new ArrayList<>();

    // Add Node
    public void addNode(NetworkNode node) {

        networkNodes.add(node);

    }

    // Get All Nodes
    public ArrayList<NetworkNode> getAllNodes() {

        return networkNodes;

    }

    // Search Node
    public NetworkNode findNode(String nodeId) {

        for (NetworkNode node : networkNodes) {

            if (node.getNodeId().equalsIgnoreCase(nodeId)) {

                return node;

            }

        }

        return null;

    }

    // Delete Node
    public boolean deleteNode(String nodeId) {

        NetworkNode node = findNode(nodeId);

        if (node != null) {

            networkNodes.remove(node);

            return true;

        }

        return false;

    }

}