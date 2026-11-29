public class CashPayment implements Payment {
    public void pay(double amount) {
        System.out.println("Payment method: Cash | Payment successful. Tk. " + amount);
    }
}
