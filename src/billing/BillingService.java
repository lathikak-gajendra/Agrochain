package billing;

import entity.Bill;

public class BillingService {

    private BillingRepository repository =
            new BillingRepository();

    private BillGenerator generator =
            new BillGenerator();

    // Generate Bill
    public void createBill(double transportCost,
                           double warehouseCost) {

        Bill bill =
                generator.generateBill(transportCost,
                                       warehouseCost);

        repository.addBill(bill);

        System.out.println("\nBill Generated Successfully.");
        System.out.println(bill);

    }

    // Search Bill
    public Bill searchBill(String billId) {

        return repository.findBill(billId);

    }

    // Delete Bill
    public boolean deleteBill(String billId) {

        return repository.deleteBill(billId);

    }

    // Display Bills
    public void displayBills() {

        if (repository.getAllBills().isEmpty()) {

            System.out.println("No Bills Available.");

            return;

        }

        for (Bill bill : repository.getAllBills()) {

            System.out.println("----------------------------");
            System.out.println(bill);

        }

    }

}