package CheckpointFoodHall.Models;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Order {

    private final List<OrderItem> items;

    public Order() {
        this.items = new ArrayList<>();
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public BigDecimal getTotal() {

        BigDecimal total = BigDecimal.ZERO;

        for (OrderItem item : items) {
            total = total.add(item.getSubtotal());
        }

        return total;
    }

    public int getTotalQuantity() {

        int quantity = 0;

        for (OrderItem item : items) {
            quantity += item.getQuantity();
        }

        return quantity;
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public void clear() {
        items.clear();
    }
}