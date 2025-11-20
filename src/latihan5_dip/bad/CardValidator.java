package latihan5_dip.bad;

public class CardValidator {

    public boolean validate(String cardNumber) {
        System.out.println("[CardValidator] Validating card: " + cardNumber);

        boolean isValid = cardNumber.startsWith("4532");

        System.out.println(isValid ? "[CardValidator] Card is valid"
                : "[CardValidator] Card INVALID");

        return isValid;
    }
}
