package CheckpointFoodHall.UserInterface;

import CheckpointFoodHall.CraftingTableLoader;
import CheckpointFoodHall.Models.CraftingTableMenu;

public class CheckpointMain {

    public static void main(String[] args) {

        CraftingTableMenu menu = CraftingTableLoader.loadMenu();

        ConsoleUI consoleUI = new ConsoleUI(menu);

        consoleUI.start();
    }
}