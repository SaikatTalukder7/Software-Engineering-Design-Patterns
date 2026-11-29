public class NagadPayment implements Payment {
    public void pay(double amount) {
        System.out.println("Payment method: Nagad | Payment successful. Tk. " + amount);
    }
}
