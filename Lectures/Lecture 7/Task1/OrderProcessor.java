public class OrderProcessor {
    private Payment payment;
    private Notification notification;
    private OrderRepository repository;

    public OrderProcessor(Payment payment, Notification notification, OrderRepository repository) {
        this.payment = payment;
        this.notification = notification;
        this.repository = repository;
    }

    public void process(Order order, Discount discount) {
        double total = new OrderCalculator().calculateTotal(order, discount);
        payment.pay(total);
        repository.save(order);
        notification.send("Order confirmed");
    }
}
