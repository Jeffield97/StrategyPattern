public class Cart {
    private PaymentStrategy paymentStrategy = null;

    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public void checkout() {
        if (paymentStrategy == null) {
            throw new Error("Not Payment Strategy yet!");
        }
        paymentStrategy.pay();
    }
}
