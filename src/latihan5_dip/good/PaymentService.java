package latihan5_dip.good;

public class PaymentService {

    private final CardValidator validator;
    private final FraudDetector fraudDetector;
    private final PaymentGateway gateway;
    private final TransactionLogger logger;
    private final NotificationSender notificationSender;

    public PaymentService(
            CardValidator validator,
            FraudDetector fraudDetector,
            PaymentGateway gateway,
            TransactionLogger logger,
            NotificationSender notificationSender) {

        this.validator = validator;
        this.fraudDetector = fraudDetector;
        this.gateway = gateway;
        this.logger = logger;
        this.notificationSender = notificationSender;
    }

    public void processPayment(String cardNumber, double amount, String recipient) {

        System.out.println("\n=== Processing Payment (DIP) ===");

        if (!validator.validate(cardNumber)) {
            System.out.println("[PaymentService] Payment FAILED: Invalid card");
            return;
        }

        if (!fraudDetector.checkFraud(cardNumber, amount)) {
            System.out.println("[PaymentService] Payment FAILED: Fraud detected");
            return;
        }

        String txId = gateway.charge(cardNumber, amount);

        logger.log(txId, amount, "SUCCESS");

        notificationSender.sendNotification(recipient,
                "Payment Successful - Amount: Rp " + amount);

        System.out.println("[PaymentService] PAYMENT SUCCESSFUL ✓");
    }
}
