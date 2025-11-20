import java.util.Date;
import java.util.Scanner;

public class Payment {
    // Payment method constants
    public static final String CASH = "Cash";
    public static final String E_WALLET = "E-Wallet";
    public static final String DEBIT_CARD = "Debit Card";
    public static final String CREDIT_CARD = "Credit Card";

    private static int nextPaymentID = 1;
    
    private int paymentID;
    private TicketBooking booking;
    private double amount;
    private String paymentMethod;
    private String transactionID;
    private String status;
    private Date transactionTime;

    public Payment(TicketBooking booking, String paymentMethod) {
        this.paymentID = nextPaymentID++;
        this.booking = booking;
        this.amount = booking.getPrice();
        this.paymentMethod = paymentMethod;
        this.status = "Pending";
    }

    // Getters and setters
    public int getPaymentID() {
        return paymentID;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public String getStatus() {
        return status;
    }

    // Payment processing
    public boolean processPayment() {
        if ("Pending".equals(status)) {
            status = "Completed";
            transactionTime = new Date();
            transactionID = "TXN" + System.currentTimeMillis();
            if (booking != null) {
                booking.setStatus("Confirmed");
            }
            return true;
        }
        return false;
    }

    public boolean processRefund() {
        if ("Completed".equals(status)) {
            status = "Refunded";
            if (booking != null) {
                booking.setStatus("Refunded");
            }
            return true;
        }
        return false;
    }

    // Payment processor
    public static class PaymentProcessor {
        private static Scanner scanner = new Scanner(System.in);

        public static Payment processPayment(TicketBooking booking) {
            System.out.println("\n-----+ [ PAYMENT METHODS ] +-----");
            System.out.println("| 1. " + CASH);
            System.out.println("| 2. " + E_WALLET);
            System.out.println("| 3. " + DEBIT_CARD);
            System.out.println("| 4. " + CREDIT_CARD);
            System.out.println("| 0. Cancel Payment");
            System.out.print("| Select payment method (0-4): ");
            
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline
            
            if (choice == 0) {
                System.out.println("| Payment cancelled by user");
                return null;
            }

            switch (choice) {
                case 1:
                    return handleCashPayment(booking);
                case 2:
                    return handleDigitalPayment(booking, E_WALLET);
                case 3:
                    return handleDigitalPayment(booking, DEBIT_CARD);
                case 4:
                    return handleDigitalPayment(booking, CREDIT_CARD);
                default:
                    System.out.println("| Invalid option. Please try again.");
                    return processPayment(booking); // Retry
            }
        }

        private static Payment handleCashPayment(TicketBooking booking) {
            double amountDue = booking.getPrice();
            System.out.printf("| Amount due: RM%.2f%n", amountDue);
            
            while (true) {
                try {
                    System.out.print("| Enter cash amount (or 0 to cancel): RM");
                    double amountPaid = scanner.nextDouble();
                    scanner.nextLine(); // consume newline
                    
                    if (amountPaid == 0) {
                        System.out.println("| Cash payment cancelled.");
                        return null;
                    }
                    
                    if (amountPaid < amountDue) {
                        System.out.println("| Insufficient amount. Please pay the full amount.");
                    } else {
                        double change = amountPaid - amountDue;
                        System.out.printf("| Payment received. Change: RM%.2f%n", change);
                        Payment payment = new Payment(booking, CASH);
                        payment.processPayment();
                        return payment;
                    }
                } catch (Exception e) {
                    System.out.println("| Invalid amount. Please enter a valid number.");
                    scanner.nextLine(); // clear invalid input
                }
            }
        }

        private static Payment handleDigitalPayment(TicketBooking booking, String method) {
            System.out.println("| Processing " + method + " payment...");
            try {
                // Simulate processing delay
                Thread.sleep(1000);
                Payment payment = new Payment(booking, method);
                payment.processPayment();
                System.out.println("| Payment successful!");
                return payment;
            } catch (InterruptedException e) {
                System.out.println("| Payment processing interrupted.");
                return null;
            }
        }
    }
}