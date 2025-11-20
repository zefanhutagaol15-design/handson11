package latihan5_dip.bad;

public class FraudDetector {

    public boolean checkFraud(String cardNumber, double amount) {
        System.out.println("[FraudDetector] Checking fraud for amount: " + amount);

        boolean fraud = amount > 500000;

        System.out.println(fraud ? "[FraudDetector] FRAUD DETECTED"
                : "[FraudDetector] No fraud detected");

        return !fraud;
    }
}
