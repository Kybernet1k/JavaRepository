import java.util.ArrayList;
import java.util.List;

public class OrderHistory {
    private List<Order> orders = new ArrayList<>();

    public void addOrder(Order order) {
        orders.add(order);
    }

    public void showHistory() {
        if (orders.isEmpty()) {
            System.out.println("Історія замовлень порожня");
        } else {
            System.out.println("Історія замовлень:");
            for (Order order : orders) {
                System.out.println(order);
                System.out.println("--------------");
            }
        }
    }
}
