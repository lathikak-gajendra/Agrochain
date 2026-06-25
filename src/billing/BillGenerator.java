package billing;

import entity.Bill;
import utils.IDGenerator;

public class BillGenerator {

    public Bill generateBill(double transportCost,
                             double warehouseCost) {

        String billId = IDGenerator.generateBillId();

        double total = transportCost + warehouseCost;

        return new Bill(billId,
                        transportCost,
                        warehouseCost,
                        total);

    }

}