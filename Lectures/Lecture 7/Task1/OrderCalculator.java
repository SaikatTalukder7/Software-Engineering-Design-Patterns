public class OrderCalculator {
    public double calculateTotal(Order order, Discount discount) {
        return order.getAmount() - discount.calculate(order.getAmount());
    }
}
