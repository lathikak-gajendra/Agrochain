package billing;

import java.util.ArrayList;

import entity.Bill;

public class BillingRepository {

    private static ArrayList<Bill> bills = new ArrayList<>();

    // Add Bill
    public void addBill(Bill bill) {

        bills.add(bill);

    }

    // Get All Bills
    public ArrayList<Bill> getAllBills() {

        return bills;

    }

    // Search Bill
    public Bill findBill(String billId) {

        for (Bill bill : bills) {

            if (bill.getBillId().equalsIgnoreCase(billId)) {

                return bill;

            }

        }

        return null;

    }

    // Delete Bill
    public boolean deleteBill(String billId) {

        Bill bill = findBill(billId);

        if (bill != null) {

            bills.remove(bill);

            return true;

        }

        return false;

    }

}