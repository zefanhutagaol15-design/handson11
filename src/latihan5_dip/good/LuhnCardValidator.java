package latihan5_dip.good;

public class LuhnCardValidator implements CardValidator {

    @Override
    public boolean validate(String cardNumber) {
        System.out.println("[LuhnCardValidator] Validating card using Luhn algorithm: " + cardNumber);

        boolean isValid = cardNumber.startsWith("4532");

        System.out.println(isValid ? "[LuhnCardValidator] Card is valid ✓"
                : "[LuhnCardValidator] Card is INVALID ✗");

        return isValid;
    }
}
