package utils;

import java.util.Random;

public class IDGenerator {

    private static Random random = new Random();

    public static String generateFarmerId() {
        return "FARM" + (1000 + random.nextInt(9000));
    }

    public static String generateBatchId() {
        return "BATCH" + (1000 + random.nextInt(9000));
    }

    public static String generateWarehouseId() {
        return "WH" + (1000 + random.nextInt(9000));
    }

    public static String generateDeliveryId() {
        return "DEL" + (1000 + random.nextInt(9000));
    }

    public static String generateBillId() {
        return "BILL" + (1000 + random.nextInt(9000));
    }

    public static String generatePaymentId() {
        return "PAY" + (1000 + random.nextInt(9000));
    }

    public static String generateReportId() {
        return "REP" + (1000 + random.nextInt(9000));
    }
}