package entity;

public class Bill {

    private String billId;
    private double transportCost;
    private double warehouseCost;
    private double totalAmount;

    public Bill() {
    }

    public Bill(String billId, double transportCost, double warehouseCost, double totalAmount) {
        this.billId = billId;
        this.transportCost = transportCost;
        this.warehouseCost = warehouseCost;
        this.totalAmount = totalAmount;
    }

    public String getBillId() {
        return billId;
    }

    public void setBillId(String billId) {
        this.billId = billId;
    }

    public double getTransportCost() {
        return transportCost;
    }

    public void setTransportCost(double transportCost) {
        this.transportCost = transportCost;
    }

    public double getWarehouseCost() {
        return warehouseCost;
    }

    public void setWarehouseCost(double warehouseCost) {
        this.warehouseCost = warehouseCost;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    @Override
    public String toString() {
        return "Bill ID          : " + billId +
                "\nTransport Cost  : ₹" + transportCost +
                "\nWarehouse Cost  : ₹" + warehouseCost +
                "\nTotal Amount    : ₹" + totalAmount;
    }
}