public class PayPalPayment implements PaymentStrategy {
    public void pay(int amount) {
        System.out.println("Оплата PayPal: " + amount);
    }
}