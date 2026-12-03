package CheckpointFoodHall.Models;

import CheckpointFoodHall.Menu.MenuItem;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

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

    public void addItem(
            MenuItem menuItem,
            int quantity,
            Map<String, List<CustomizationOption>> customizations) {

        if (quantity < 1) {
            throw new IllegalArgumentException(
                    "Quantity must be at least one."
            );
        }

        for (OrderItem existingItem : items) {

            boolean sameItem = existingItem.getMenuItem()
                    .getId().equals(menuItem.getId());

            if (sameItem && existingItem.hasSameCustomizations(
                    customizations)) {

                existingItem.setQuantity(
                        existingItem.getQuantity() + quantity
                );

                return;
            }
        }

        items.add(
                new OrderItem(
                        menuItem,
                        quantity,
                        customizations
                )
        );
    }
}

