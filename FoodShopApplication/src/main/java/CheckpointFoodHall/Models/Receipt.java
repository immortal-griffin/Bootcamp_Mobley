package CheckpointFoodHall.Models;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Receipt {

    private final String receiptId;
    private final String restaurantName;
    private final LocalDateTime transactionDate;
    private final List<OrderItem> items;
    private final BigDecimal total;

    public Receipt(String restaurantName, Order order) {

        this.receiptId = UUID.randomUUID()
                .toString()
                .substring(0, 8)
                .toUpperCase();

        this.restaurantName = restaurantName;
        this.transactionDate = LocalDateTime.now();
        this.items = new ArrayList<>();

        for (OrderItem item : order.getItems()) {

            items.add(new OrderItem(
                    item.getMenuItem(),
                    item.getQuantity(),
                    item.getSelectedCustomizations()
            ));
        }

        this.total = order.getTotal();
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
}
