public class Strategy {

    public static void main(String[] args) {
        System.out.println("==Proceso de compra==");
        Cart cart = new Cart();
        cart.setPaymentStrategy(new PaypalStrategy("jchariguaman@gmail.com"));
        cart.checkout();
        cart.setPaymentStrategy(new CreditCard("12312321"));
        cart.checkout();
    }
}