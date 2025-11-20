package latihan5_dip.good;

public class RuleBasedFraudDetector implements FraudDetector {

    @Override
    public boolean checkFraud(String cardNumber, double amount) {
        System.out.println("[RuleBasedFraudDetector] Checking fraud for amount: " + amount);

        boolean isFraud = amount > 500000;

        System.out.println(isFraud ? "[RuleBasedFraudDetector] FRAUD DETECTED ✗"
                : "[RuleBasedFraudDetector] No fraud detected ✓");

        return !isFraud;
    }
}
