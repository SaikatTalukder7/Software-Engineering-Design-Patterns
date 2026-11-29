public class StaffObserver implements OrderObserver {
    private Notification notification;

    public StaffObserver(Notification notification) {
        this.notification = notification;
    }

    public void update(OrderStatus status) {
        notification.send("Order status: " + status + " | Staff notified");
    }
}
