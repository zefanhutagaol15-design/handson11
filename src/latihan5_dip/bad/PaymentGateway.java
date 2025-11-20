package latihan5_dip.bad;

public class PaymentGateway {

    public String charge(String cardNumber, double amount) {
        System.out.println("[PaymentGateway] Charging " + amount + " to card: " + cardNumber);
        return "TXN-12345";
    }
}
