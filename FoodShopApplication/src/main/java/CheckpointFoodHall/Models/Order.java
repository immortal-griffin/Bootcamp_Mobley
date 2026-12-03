package CheckpointFoodHall.Models;

import CheckpointFoodHall.Menu.MenuItem;
import CheckpointFoodHall.RestaurantInfo;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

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

    // Add an item from any restaurant
    public void addItem(
            RestaurantInfo restaurant,
            MenuItem menuItem,
            int quantity,
            Map<String, List<CustomizationOption>> customizations) {

        Objects.requireNonNull(restaurant, "Restaurant is required");
        Objects.requireNonNull(menuItem, "Menu item is required");
        Objects.requireNonNull(customizations, "Customizations are required");

        if (quantity < 1) {
            throw new IllegalArgumentException(
                    "Quantity must be at least one."
            );
        }

        // Check currency compatibility
        if (!items.isEmpty()) {

            String orderCurrency = items.get(0)
                    .getRestaurant().getCurrency();

            if (!Objects.equals(
                    orderCurrency, restaurant.getCurrency())) {

                throw new IllegalArgumentException(
                        "Cannot combine items with different currencies."
                );
            }
        }

        // Merge matching items from the same restaurant
        for (OrderItem existingItem : items) {

            if (existingItem.canMergeWith(
                    restaurant,
                    menuItem,
                    customizations)) {

                existingItem.setQuantity(
                        Math.addExact(
                                existingItem.getQuantity(),
                                quantity
                        )
                );

                return;
            }
        }

        // Create a new order line
        items.add(
                new OrderItem(
                        restaurant,
                        menuItem,
                        quantity,
                        customizations
                )
        );
    }

    // Group order items by restaurant ID
    public Map<String, List<OrderItem>> getItemsByRestaurant() {

        Map<String, List<OrderItem>> groupedItems =
                new LinkedHashMap<>();

        for (OrderItem item : items) {

            groupedItems.computeIfAbsent(
                    item.getRestaurantId(),
                    key -> new ArrayList<>()
            ).add(item);
        }

        return groupedItems;
    }

    // Calculate the subtotal for a specific restaurant
    public BigDecimal getRestaurantSubtotal(String restaurantId) {

        BigDecimal subtotal = BigDecimal.ZERO;

        for (OrderItem item : items) {

            if (item.getRestaurantId().equals(restaurantId)) {
                subtotal = subtotal.add(item.getSubtotal());
            }
        }

        return subtotal;
    }

    // Calculate the quantity ordered from a specific restaurant
    public int getRestaurantQuantity(String restaurantId) {

        int quantity = 0;

        for (OrderItem item : items) {

            if (item.getRestaurantId().equals(restaurantId)) {
                quantity += item.getQuantity();
            }
        }

        return quantity;
    }

    // Count the restaurants represented in the order
    public int getRestaurantCount() {
        return getItemsByRestaurant().size();
    }
}

