package billing;

public class PaymentManager {

    public void makePayment(String paymentMode,
                            double amount) {

        System.out.println("\n========== PAYMENT ==========");

        System.out.println("Payment Mode : " + paymentMode);

        System.out.println("Amount Paid : ₹" + amount);

        System.out.println("Payment Successful.");

    }

}