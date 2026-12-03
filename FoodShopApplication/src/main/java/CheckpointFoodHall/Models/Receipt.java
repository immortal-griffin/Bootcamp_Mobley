package CheckpointFoodHall.Models;

import CheckpointFoodHall.RestaurantInfo;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class Receipt {

    private final String receiptId;
    private final String restaurantName;
    private final LocalDateTime transactionDate;
    private final List<OrderItem> items;
    private final BigDecimal total;

    public Receipt(Order order) {

        this.receiptId = UUID.randomUUID()
                .toString()
                .substring(0, 8)
                .toUpperCase();

        this.transactionDate = LocalDateTime.now();
        this.items = new ArrayList<>();

        for (OrderItem item : order.getItems()) {

            RestaurantInfo originalRestaurant =
                    item.getRestaurant();

            RestaurantInfo restaurantSnapshot =
                    new RestaurantInfo(
                            originalRestaurant.getId(),
                            originalRestaurant.getName(),
                            originalRestaurant.getCurrency()
                    );

            Map<String, List<CustomizationOption>> customizations =
                    new LinkedHashMap<>();

            for (Map.Entry<String, List<CustomizationOption>> entry
                    : item.getSelectedCustomizations().entrySet()) {

                customizations.put(
                        entry.getKey(),
                        new ArrayList<>(entry.getValue())
                );
            }

            items.add(new OrderItem(
                    restaurantSnapshot,
                    item.getMenuItem(),
                    item.getQuantity(),
                    customizations
            ));
        }

        this.total = order.getTotal();

        if (getRestaurantCount() == 1) {

            this.restaurantName =
                    items.get(0).getRestaurantName();

        } else {

            this.restaurantName = "Checkpoint Food Hall";
        }
    }

    public String getReceiptId() {
        return receiptId;
    }

    public String getRestaurantName() {
        return restaurantName;
    }

    public LocalDateTime getTransactionDate() {
        return transactionDate;
    }

    public List<OrderItem> getItems() {
        return List.copyOf(items);
    }

    public BigDecimal getTotal() {
        return total;
    }

    public int getTotalQuantity() {

        int quantity = 0;

        for (OrderItem item : items) {
            quantity += item.getQuantity();
        }

        return quantity;
    }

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

    public BigDecimal getRestaurantSubtotal(String restaurantId) {

        BigDecimal subtotal = BigDecimal.ZERO;

        for (OrderItem item : items) {

            if (item.getRestaurantId().equals(restaurantId)) {
                subtotal = subtotal.add(item.getSubtotal());
            }
        }

        return subtotal;
    }

    public int getRestaurantCount() {
        return getItemsByRestaurant().size();
    }
}
