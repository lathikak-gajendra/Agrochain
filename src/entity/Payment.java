package entity;

public class Payment {

    private String paymentId;
    private String paymentMode;
    private double amount;
    private String paymentStatus;

    public Payment() {
    }

    public Payment(String paymentId, String paymentMode, double amount, String paymentStatus) {
        this.paymentId = paymentId;
        this.paymentMode = paymentMode;
        this.amount = amount;
        this.paymentStatus = paymentStatus;
    }

    public String getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(String paymentId) {
        this.paymentId = paymentId;
    }

    public String getPaymentMode() {
        return paymentMode;
    }

    public void setPaymentMode(String paymentMode) {
        this.paymentMode = paymentMode;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    @Override
    public String toString() {
        return "Payment ID : " + paymentId +
                "\nMode       : " + paymentMode +
                "\nAmount     : ₹" + amount +
                "\nStatus     : " + paymentStatus;
    }
}