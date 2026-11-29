public class BkashPayment implements Payment {
    public void pay(double amount) {
        System.out.println("Payment method: Bkash | Payment successful. Tk. " + amount);
    }
}
