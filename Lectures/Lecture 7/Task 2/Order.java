import java.util.ArrayList;
import java.util.List;

public class Order {
    private int id;
    private Food food;
    private OrderStatus status;
    private List<OrderObserver> observers = new ArrayList<>();

    public Order(int id, Food food) {
        this.id = id;
        this.food = food;
    }

    public int getId() {
        return id;
    }

    public Food getFood() {
        return food;
    }

    public void addObserver(OrderObserver observer) {
        observers.add(observer);
    }

    public void setStatus(OrderStatus status) {
        if (this.status == status)
            return;
        this.status = status;
        for (OrderObserver observer : observers)
            observer.update(status);
    }

    public int getAmount() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getAmount'");
    }
}
