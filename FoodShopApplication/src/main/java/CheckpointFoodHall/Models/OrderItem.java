package CheckpointFoodHall.Models;

import CheckpointFoodHall.Menu.MenuItem;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class OrderItem {

    private MenuItem menuItem;
    private int quantity;

    private Map<String, List<CustomizationOption>> selectedCustomizations;

    public OrderItem(MenuItem menuItem, int quantity) {
        this(menuItem, quantity, new HashMap<>());
    }

    public OrderItem(MenuItem menuItem, int quantity,
                     Map<String, List<CustomizationOption>> selectedCustomizations) {

        this.menuItem = menuItem;
        this.quantity = quantity;
        this.selectedCustomizations = selectedCustomizations;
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

    public Map<String, List<CustomizationOption>> getSelectedCustomizations() {
        return selectedCustomizations;
    }

    public BigDecimal getUnitPrice() {

        BigDecimal price = menuItem.getBasePrice();

        for (List<CustomizationOption> options : selectedCustomizations.values()) {

            for (CustomizationOption option : options) {

                price = price.add(option.getPriceAdjustment());
            }
        }

        return price;
    }

    public BigDecimal getSubtotal() {

        return getUnitPrice().multiply(BigDecimal.valueOf(quantity));
    }

    public boolean hasSameCustomizations(
            Map<String, List<CustomizationOption>> otherCustomizations) {

        if (selectedCustomizations.size() != otherCustomizations.size()) {
            return false;
        }

        for (String groupName : selectedCustomizations.keySet()) {

            List<CustomizationOption> currentOptions =
                    selectedCustomizations.get(groupName);

            List<CustomizationOption> otherOptions =
                    otherCustomizations.get(groupName);

            if (otherOptions == null
                    || currentOptions.size() != otherOptions.size()) {
                return false;
            }

            for (int i = 0; i < currentOptions.size(); i++) {

                if (!currentOptions.get(i).getName()
                        .equals(otherOptions.get(i).getName())) {
                    return false;
                }
            }
        }

        return true;
    }
}