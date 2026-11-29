public class DatabaseRepository implements OrderRepository {
    public void save(Order order) {
        System.out.println("Saving order to database");
    }
}
