public class Main {
    public static void main(String[] args) {
        PaymentContext ch = new PaymentContext(new CardPayment());
        ch.pay(20);

        ch.setStrategy(new PayPalPayment());
        ch.pay(50);
    }
}