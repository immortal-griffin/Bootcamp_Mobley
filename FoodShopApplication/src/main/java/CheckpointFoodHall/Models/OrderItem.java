package CheckpointFoodHall.Models;

import CheckpointFoodHall.Menu.MenuItem;

import java.math.BigDecimal;

public class OrderItem {

    private MenuItem menuItem;
    private int quantity;

    public OrderItem(MenuItem menuItem, int quantity) {
        this.menuItem = menuItem;
        this.quantity = quantity;
    }

    public MenuItem getMenuItem() {
        return menuItem;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getSubtotal() {
        return menuItem.getBasePrice()
                .multiply(BigDecimal.valueOf(quantity));
    }
}