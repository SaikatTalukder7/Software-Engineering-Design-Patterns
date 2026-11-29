public class CardPayment implements Payment {
    public void pay(double amount) {
        System.out.println("Payment method: Card | Payment successful. Tk. " + amount);
    }
}
