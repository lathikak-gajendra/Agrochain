package entity;

public class Crop {

    private String batchId;
    private String cropName;
    private int quantity;
    private double price;

    public Crop() {
    }

    public Crop(String batchId, String cropName, int quantity, double price) {
        this.batchId = batchId;
        this.cropName = cropName;
        this.quantity = quantity;
        this.price = price;
    }

    public String getBatchId() {
        return batchId;
    }

    public void setBatchId(String batchId) {
        this.batchId = batchId;
    }

    public String getCropName() {
        return cropName;
    }

    public void setCropName(String cropName) {
        this.cropName = cropName;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Batch ID  : " + batchId +
                "\nCrop Name : " + cropName +
                "\nQuantity  : " + quantity +
                "\nPrice     : ₹" + price;
    }
}