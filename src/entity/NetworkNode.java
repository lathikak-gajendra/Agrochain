package entity;

public class NetworkNode {

    private String nodeId;
    private String nodeName;
    private String nodeType;

    public NetworkNode() {
    }

    public NetworkNode(String nodeId, String nodeName, String nodeType) {
        this.nodeId = nodeId;
        this.nodeName = nodeName;
        this.nodeType = nodeType;
    }

    public String getNodeId() {
        return nodeId;
    }

    public void setNodeId(String nodeId) {
        this.nodeId = nodeId;
    }

    public String getNodeName() {
        return nodeName;
    }

    public void setNodeName(String nodeName) {
        this.nodeName = nodeName;
    }

    public String getNodeType() {
        return nodeType;
    }

    public void setNodeType(String nodeType) {
        this.nodeType = nodeType;
    }

    @Override
    public String toString() {
        return "Node ID   : " + nodeId +
                "\nNode Name : " + nodeName +
                "\nType      : " + nodeType;
    }
}