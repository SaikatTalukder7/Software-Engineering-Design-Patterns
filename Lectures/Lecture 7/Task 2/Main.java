public class Main {
    public static void main(String[] args) {
        Order order = new Order(101, new ExtraMeat(new ExtraCheese(new Pizza())));
        order.addObserver(new CustomerObserver(new SMSNotification()));
        order.addObserver(new StaffObserver(new EmailNotification()));
        new OrderProcessor(new BkashPayment(), new PremiumDiscount()).process(order);
        order.setStatus(OrderStatus.Preparing);
        order.setStatus(OrderStatus.Delivered);
        System.out.println();
        Order second = new Order(102, new ExtraSauce(new Burger()));
        second.addObserver(new CustomerObserver(new EmailNotification()));
        second.addObserver(new StaffObserver(new SMSNotification()));
        new OrderProcessor(new CashPayment(), new RegularDiscount()).process(second);
        second.setStatus(OrderStatus.Cancelled);
        System.out.println();
        Order third = new Order(103, new Sandwich());
        third.addObserver(new CustomerObserver(new SMSNotification()));
        third.addObserver(new StaffObserver(new EmailNotification()));
        new OrderProcessor(new CardPayment(), new FestivalDiscount()).process(third);
        third.setStatus(OrderStatus.Preparing);
        third.setStatus(OrderStatus.Delivered);
    }
}
