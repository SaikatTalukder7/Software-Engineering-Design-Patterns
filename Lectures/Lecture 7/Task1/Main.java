public class Main {
    public static void main(String[] args) {
        Payment[] payments = { new CashPayment(), new CardPayment(), new BkashPayment(), new NagadPayment() };
        Notification[] notifications = { new EmailNotification(), new SMSNotification() };
        Discount[] discounts = { new RegularDiscount(), new PremiumDiscount() };
        for (int i = 0; i < payments.length; i++) {
            OrderProcessor processor = new OrderProcessor(payments[i], notifications[i % 2], new DatabaseRepository());
            OrderCustomer customer;
            if (i % 2 == 0)
                customer = new OnlineCustomer(processor);
            else
                customer = new InStoreCustomer(processor);
            customer.placeOrder(new Order(1000, null), discounts[i % 2]);
            if (customer instanceof DeliveryTrackable)
                ((DeliveryTrackable) customer).trackDelivery();
            System.out.println();
        }
    }
}
