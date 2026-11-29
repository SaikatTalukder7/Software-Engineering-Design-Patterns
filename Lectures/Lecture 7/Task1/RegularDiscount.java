public class RegularDiscount implements Discount {
    public double calculate(double amount) {
        return amount * 0.05;
    }
}
