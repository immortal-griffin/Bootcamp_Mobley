package CheckpointFoodHall.UserInterface;

import CheckpointFoodHall.RestaurantMenuLoader;
import CheckpointFoodHall.Models.RestaurantMenu;

import java.util.LinkedHashMap;
import java.util.Map;

public class CheckpointMain {

    public static void main(String[] args) {

        Map<String, RestaurantMenu> menus =
                new LinkedHashMap<>();

        registerMenu(menus, "crafting_table_menu.json");

        registerMenu(menus, "night_city_noodles_menu.json");

        registerMenu(menus, "atomic_bites_menu.json");

        registerMenu(menus, "poke_pantry_menu.json");

        ConsoleUI consoleUI = new ConsoleUI(menus);

        consoleUI.start();
    }

    private static void registerMenu(
            Map<String, RestaurantMenu> menus,
            String fileName) {

        RestaurantMenu menu =
                RestaurantMenuLoader.loadMenu(fileName);

        menus.put(
                menu.getRestaurant().getId(),
                menu
        );
    }
}