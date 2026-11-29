public class OnlineCustomer implements OrderCustomer, DeliveryTrackable {
    private OrderProcessor processor;

    public OnlineCustomer(OrderProcessor processor) {
        this.processor = processor;
    }

    public void placeOrder(Order order, Discount discount) {
        processor.process(order);
    }

    public void trackDelivery() {
        System.out.println("Delivery is on the way.");
    }
}
