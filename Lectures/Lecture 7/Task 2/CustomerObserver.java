public class CustomerObserver implements OrderObserver {
    private Notification notification;

    public CustomerObserver(Notification notification) {
        this.notification = notification;
    }

    public void update(OrderStatus status) {
        notification.send("Order status: " + status + " | Customer notified");
    }
}
