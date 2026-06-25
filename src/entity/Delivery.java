package entity;

public class Delivery {

    private String deliveryId;
    private String source;
    private String destination;
    private String status;

    public Delivery() {
    }

    public Delivery(String deliveryId, String source, String destination, String status) {
        this.deliveryId = deliveryId;
        this.source = source;
        this.destination = destination;
        this.status = status;
    }

    public String getDeliveryId() {
        return deliveryId;
    }

    public void setDeliveryId(String deliveryId) {
        this.deliveryId = deliveryId;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Delivery ID : " + deliveryId +
                "\nSource      : " + source +
                "\nDestination : " + destination +
                "\nStatus      : " + status;
    }
}