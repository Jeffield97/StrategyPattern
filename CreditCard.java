public class CreditCard implements PaymentStrategy {
    private String creditCardNumber;

    public CreditCard(String creditCardNumber) {
        this.creditCardNumber = creditCardNumber;
    }

    @Override
    public void pay() {
        System.out.println(String.format("Paying with credit card number %s", creditCardNumber));
    }

}
