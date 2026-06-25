package billing;

import entity.Bill;

public class InvoiceGenerator {

    public void generateInvoice(Bill bill) {

        System.out.println("\n========== INVOICE ==========");

        if (bill != null) {

            System.out.println(bill);

        } else {

            System.out.println("Bill Not Found.");

        }

    }

}