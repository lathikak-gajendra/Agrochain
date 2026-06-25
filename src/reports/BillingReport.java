package reports;

import billing.BillingRepository;
import entity.Bill;

public class BillingReport {

    public void generateReport() {

        BillingRepository repository = new BillingRepository();

        System.out.println("\n========== BILLING REPORT ==========");

        if (repository.getAllBills().isEmpty()) {

            System.out.println("No Bills Available.");
            return;

        }

        for (Bill bill : repository.getAllBills()) {

            System.out.println("--------------------------------");
            System.out.println(bill);

        }

    }

}