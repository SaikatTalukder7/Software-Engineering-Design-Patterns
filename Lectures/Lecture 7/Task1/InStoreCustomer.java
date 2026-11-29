public class InStoreCustomer implements OrderCustomer {
    private OrderProcessor processor;

    public InStoreCustomer(OrderProcessor processor) {
        this.processor = processor;
    }

    public void placeOrder(Order order, Discount discount) {
        processor.process(order);
    }
}
