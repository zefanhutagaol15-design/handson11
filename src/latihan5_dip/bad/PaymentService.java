package latihan5_dip.bad;

// BAD: High-level module depend on low-level modules
public class PaymentService {

    private CardValidator cardValidator;
    private FraudDetector fraudDetector;
    private PaymentGateway paymentGateway;
    private TransactionLogger logger;
    private NotificationSender notificationSender;

    public PaymentService() {
        // BAD: Directly instantiating dependencies (tight coupling)
        this.cardValidator = new CardValidator();
        this.fraudDetector = new FraudDetector();
        this.paymentGateway = new PaymentGateway();
        this.logger = new TransactionLogger();
        this.notificationSender = new NotificationSender();
    }

    public void processPayment(String cardNumber, double amount, String recipient) {
        System.out.println("\n=== Processing Payment (BAD DIP) ===");

        if (!cardValidator.validate(cardNumber)) {
            System.out.println("[PaymentService] Payment FAILED: Invalid card");
            return;
        }

        if (!fraudDetector.checkFraud(cardNumber, amount)) {
            System.out.println("[PaymentService] Payment FAILED: Fraud detected");
            return;
        }

        String txId = paymentGateway.charge(cardNumber, amount);
        logger.log(txId, amount, "SUCCESS");

        notificationSender.sendNotification(recipient, "Payment Successful!");

        System.out.println("[PaymentService] PAYMENT SUCCESSFUL");
    }
}
