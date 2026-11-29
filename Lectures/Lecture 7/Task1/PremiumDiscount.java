public class PremiumDiscount implements Discount {
    public double calculate(double amount) {
        return amount * 0.1;
    }
}
