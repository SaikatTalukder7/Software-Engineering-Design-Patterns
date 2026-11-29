public class FestivalDiscount implements Discount {
    public double calculate(double amount) {
        return amount * 0.15;
    }
}
