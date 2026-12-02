package CheckpointFoodHall.UserInterface;

import CheckpointFoodHall.CraftingTableLoader;
import CheckpointFoodHall.Models.CraftingTableMenu;
import CheckpointFoodHall.Menu.MenuItem;

public class CheckpointMain {

    public static void main(String[] args) {

        CraftingTableMenu menu = CraftingTableLoader.loadMenu();

        System.out.println("==============================");
        System.out.println("     CHECKPOINT JSON TEST");
        System.out.println("==============================");

        System.out.println("Restaurant: "
                + menu.getRestaurant().getName());

        System.out.println("Total Menu Items: "
                + menu.getMenuItems().size());

        System.out.println("\nAvailable Menu Items:");

        for (MenuItem item : menu.getMenuItems()) {

            System.out.println(
                    item.getName() + " - $"
                            + item.getBasePrice()
            );
        }
    }
}