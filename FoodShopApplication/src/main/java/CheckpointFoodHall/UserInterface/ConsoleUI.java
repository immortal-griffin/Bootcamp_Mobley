package CheckpointFoodHall.UserInterface;

import CheckpointFoodHall.Models.CraftingTableMenu;
import CheckpointFoodHall.TheCraftingTable.CraftingTableUI;

import java.util.Scanner;

public class ConsoleUI {

    private Scanner scanner = new Scanner(System.in);
    private CraftingTableMenu menu;

    public ConsoleUI(CraftingTableMenu menu) {
        this.menu = menu;
    }

    public void start() {

        boolean running = true;

        System.out.println("==================================");
        System.out.println("       WELCOME TO CHECKPOINT");
        System.out.println("  Refuel for your next adventure.");
        System.out.println("==================================");

        while (running) {

            displayMainMenu();

            int choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    CraftingTableUI craftingTable =
                            new CraftingTableUI(scanner, menu);
                    craftingTable.start();
                    break;

                case 2:
                    System.out.println("\nNight City Noodles is coming soon!");
                    break;

                case 3:
                    System.out.println("\nAtomic Bites is coming soon!");
                    break;

                case 4:
                    System.out.println("\nPoke Pantry is coming soon!");
                    break;

                case 5:
                    System.out.println("\nThe Great Hall is coming soon!");
                    break;

                case 0:
                    System.out.println("\nThanks for stopping by Checkpoint!");
                    running = false;
                    break;

                default:
                    System.out.println("\nInvalid selection. Please choose 0-5.");
                    break;
            }
        }

        scanner.close();
    }

    private void displayMainMenu() {

        System.out.println("\nNow serving: The Crafting Table");
        System.out.println("\nAvailable Restaurants:");

        System.out.println("1. The Crafting Table");
        System.out.println("2. Night City Noodles");
        System.out.println("3. Atomic Bites");
        System.out.println("4. Poke Pantry");
        System.out.println("5. The Great Hall");
        System.out.println("0. Exit");

        System.out.print("\nChoose a restaurant (0-5): ");
    }
}