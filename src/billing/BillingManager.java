package billing;

import java.util.Scanner;

import entity.Bill;

public class BillingManager {

    private Scanner scanner = new Scanner(System.in);

    private BillingService service =
            new BillingService();

    private PaymentManager payment =
            new PaymentManager();

    private InvoiceGenerator invoice =
            new InvoiceGenerator();

    public void billingMenu() {

        int choice;

        do {

            System.out.println("\n========== BILLING ==========");
            System.out.println("1. Generate Bill");
            System.out.println("2. Search Bill");
            System.out.println("3. Delete Bill");
            System.out.println("4. Display Bills");
            System.out.println("5. Make Payment");
            System.out.println("6. Generate Invoice");
            System.out.println("7. Back");
            System.out.print("Enter Choice : ");

            choice = scanner.nextInt();

            switch (choice) {

            case 1:

                System.out.print("Transport Cost : ");

                double transport =
                        scanner.nextDouble();

                System.out.print("Warehouse Cost : ");

                double warehouse =
                        scanner.nextDouble();

                service.createBill(transport,
                                   warehouse);

                break;

            case 2:

                scanner.nextLine();

                System.out.print("Bill ID : ");

                Bill bill =
                        service.searchBill(scanner.nextLine());

                if (bill != null) {

                    System.out.println(bill);

                } else {

                    System.out.println("Bill Not Found.");

                }

                break;

            case 3:

                scanner.nextLine();

                System.out.print("Bill ID : ");

                if (service.deleteBill(scanner.nextLine())) {

                    System.out.println("Bill Deleted.");

                } else {

                    System.out.println("Bill Not Found.");

                }

                break;

            case 4:

                service.displayBills();

                break;

            case 5:

                scanner.nextLine();

                System.out.print("Payment Mode : ");

                String mode = scanner.nextLine();

                System.out.print("Amount : ");

                double amount =
                        scanner.nextDouble();

                payment.makePayment(mode,
                                    amount);

                break;

            case 6:

                scanner.nextLine();

                System.out.print("Bill ID : ");

                bill =
                        service.searchBill(scanner.nextLine());

                invoice.generateInvoice(bill);

                break;

            case 7:

                System.out.println("Returning...");

                break;

            default:

                System.out.println("Invalid Choice.");

            }

        } while (choice != 7);

    }

}