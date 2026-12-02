package CheckpointFoodHall.Models;

import CheckpointFoodHall.Menu.MenuItem;
import CheckpointFoodHall.RestaurantInfo;

import java.util.List;

public class CraftingTableMenu {

    private int schemaVersion;
    private RestaurantInfo restaurant;
    private List<MenuItem> menuItems;

    // No-argument constructor
    public CraftingTableMenu() {
    }

    // Parameterized constructor
    public CraftingTableMenu(int schemaVersion,
                             RestaurantInfo restaurant,
                             List<MenuItem> menuItems) {

        this.schemaVersion = schemaVersion;
        this.restaurant = restaurant;
        this.menuItems = menuItems;
    }

    // Getters
    public int getSchemaVersion() {
        return schemaVersion;
    }

    public RestaurantInfo getRestaurant() {
        return restaurant;
    }

    public List<MenuItem> getMenuItems() {
        return menuItems;
    }

    // Setters
    public void setSchemaVersion(int schemaVersion) {
        this.schemaVersion = schemaVersion;
    }

    public void setRestaurant(RestaurantInfo restaurant) {
        this.restaurant = restaurant;
    }

    public void setMenuItems(List<MenuItem> menuItems) {
        this.menuItems = menuItems;
    }
}
