package CheckpointFoodHall.Models;

import CheckpointFoodHall.Menu.MenuItem;
import CheckpointFoodHall.RestaurantInfo;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class OrderItem {

    private final RestaurantInfo restaurant;
    private final MenuItem menuItem;
    private int quantity;

    private Map<String, List<CustomizationOption>> selectedCustomizations;

    public OrderItem(RestaurantInfo restaurant,
                     MenuItem menuItem,
                     int quantity) {

        this(restaurant, menuItem, quantity, new HashMap<>());
    }

    public OrderItem(RestaurantInfo restaurant,
                     MenuItem menuItem,
                     int quantity,
                     Map<String, List<CustomizationOption>> selectedCustomizations) {

        this.restaurant = Objects.requireNonNull(
                restaurant, "Restaurant is required"
        );

        this.menuItem = Objects.requireNonNull(
                menuItem, "Menu item is required"
        );

        setQuantity(quantity);

        this.selectedCustomizations = Objects.requireNonNull(
                selectedCustomizations, "Customizations are required"
        );
    }

    public RestaurantInfo getRestaurant() {
        return restaurant;
    }

    public String getRestaurantId() {
        return restaurant.getId();
    }

    public String getRestaurantName() {
        return restaurant.getName();
    }

    public MenuItem getMenuItem() {
        return menuItem;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {

        if (quantity < 1) {
            throw new IllegalArgumentException(
                    "Quantity must be at least 1"
            );
        }

        this.quantity = quantity;
    }

    public Map<String, List<CustomizationOption>> getSelectedCustomizations() {
        return selectedCustomizations;
    }

    public void setSelectedCustomizations(
            Map<String, List<CustomizationOption>> selectedCustomizations) {

        this.selectedCustomizations = Objects.requireNonNull(
                selectedCustomizations, "Customizations are required"
        );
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

        return getUnitPrice().multiply(
                BigDecimal.valueOf(quantity)
        );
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

            for (CustomizationOption currentOption : currentOptions) {

                boolean matchFound = otherOptions.stream()
                        .anyMatch(option ->
                                option.getId().equals(currentOption.getId()));

                if (!matchFound) {
                    return false;
                }
            }
        }

        return true;
    }

    public boolean canMergeWith(
            RestaurantInfo otherRestaurant,
            MenuItem otherMenuItem,
            Map<String, List<CustomizationOption>> otherCustomizations) {

        return getRestaurantId().equals(otherRestaurant.getId())
                && menuItem.getId().equals(otherMenuItem.getId())
                && hasSameCustomizations(otherCustomizations);
    }
}