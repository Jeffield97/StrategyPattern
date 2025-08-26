public class PaypalStrategy implements PaymentStrategy {

    private String email;

    public PaypalStrategy(String email) {
        this.email = email;
    }

    @Override
    public void pay() {
        System.out.println(String.format("Paying with Paypal with account email: %s", email));
    }

}
