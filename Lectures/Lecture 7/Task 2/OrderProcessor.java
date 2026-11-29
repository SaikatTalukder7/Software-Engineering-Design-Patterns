public class OrderProcessor {
    private Payment payment;
    private Discount discount;

    public OrderProcessor(Payment payment, Discount discount) {
        this.payment = payment;
        this.discount = discount;
    }

    public OrderProcessor(Payment payment2, Notification notification, DatabaseRepository databaseRepository) {
        //TODO Auto-generated constructor stub
    }

    public void process(Order order) {
        String currency = AppConfig.getInstance().getCurrency();
        double subtotal = order.getFood().getCost();
        double deduction = discount.calculate(subtotal);
        System.out.println("Order ID: " + order.getId());
        System.out.println("Food: " + order.getFood().getDescription());
        System.out.println("Subtotal: " + currency + " " + subtotal);
        System.out.println(discount.getClass().getSimpleName().replace("Discount", "") + " discount: " + currency + " "
                + deduction);
        System.out.println("Final amount: " + currency + " " + (subtotal - deduction));
        payment.pay(subtotal - deduction);
        order.setStatus(OrderStatus.Pending);
    }
}
