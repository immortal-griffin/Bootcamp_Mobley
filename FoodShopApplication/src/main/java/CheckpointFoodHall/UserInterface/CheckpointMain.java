package CheckpointFoodHall.UserInterface;

import CheckpointFoodHall.RestaurantMenuLoader;
import CheckpointFoodHall.Models.RestaurantMenu;

public class CheckpointMain {

    public static void main(String[] args) {

        RestaurantMenu menu = RestaurantMenuLoader.loadMenu(
                "crafting_table_menu.json"
        );

        ConsoleUI consoleUI = new ConsoleUI(menu);

        consoleUI.start();
    }
}