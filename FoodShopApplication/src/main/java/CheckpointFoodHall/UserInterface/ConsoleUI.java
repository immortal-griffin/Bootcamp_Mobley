package CheckpointFoodHall.UserInterface;

import CheckpointFoodHall.Models.Order;
import CheckpointFoodHall.Models.RestaurantMenu;

import java.util.Map;
import java.util.Scanner;
import java.util.StringJoiner;

public class ConsoleUI {

    private final Scanner scanner = new Scanner(System.in);

    private final Map<String, RestaurantMenu> menus;

    // Shared Universal Loadout
    private final Order order = new Order();

    public ConsoleUI(Map<String, RestaurantMenu> menus) {

        this.menus = menus;
    }

    public void start() {

        boolean browsing = true;

        System.out.println("==================================");
        System.out.println("       WELCOME TO CHECKPOINT");
        System.out.println("  Refuel for your next adventure.");
        System.out.println("==================================");

        while (browsing) {

            displayMainMenu();

            int choice = readInt();

            switch (choice) {

                case 1:
                    openRestaurant(
                            "the_crafting_table",
                            "The Crafting Table"
                    );
                    break;

                case 2:
                    openRestaurant(
                            "night_city_noodles",
                            "Night City Noodles"
                    );
                    break;

                case 3:
                    openRestaurant(
                            "atomic_bites",
                            "Atomic Bites"
                    );
                    break;

                case 4:
                    openRestaurant(
                            "poke_pantry",
                            "Poké Pantry"
                    );
                    break;

                case 5:
                    openRestaurant(
                            "the_great_hall",
                            "The Great Hall"
                    );
                    break;

                case 0:

                    System.out.println(
                            "\nThanks for stopping by Checkpoint!"
                    );

                    browsing = false;
                    break;

                default:

                    System.out.println(
                            "\nInvalid selection. Please choose 0-5."
                    );

                    break;
            }
        }

        scanner.close();
    }

    private void openRestaurant(
            String restaurantId,
            String restaurantName) {

        RestaurantMenu menu = menus.get(restaurantId);

        if (menu == null) {

            System.out.println(
                    "\n" + restaurantName + " is coming soon!"
            );

            return;
        }

        RestaurantUI restaurantUI =
                new RestaurantUI(scanner, menu, order);

        restaurantUI.start();
    }

    private void displayMainMenu() {

        StringJoiner availableRestaurants =
                new StringJoiner(", ");

        for (RestaurantMenu menu : menus.values()) {

            availableRestaurants.add(
                    menu.getRestaurant().getName()
            );
        }

        System.out.println(
                "\nNow serving: " + availableRestaurants
        );

        System.out.println(
                "\n========== YOUR LOADOUT =========="
        );

        System.out.println(
                "Restaurants: " + order.getRestaurantCount()
        );

        System.out.println(
                "Total Items: " + order.getTotalQuantity()
        );

        System.out.println(
                "Order Total: $" + order.getTotal()
        );

        System.out.println("==================================");

        System.out.println("\nRestaurant Marketplace:");

        displayRestaurantOption(
                1, "the_crafting_table", "The Crafting Table"
        );

        displayRestaurantOption(
                2, "night_city_noodles", "Night City Noodles"
        );

        displayRestaurantOption(
                3, "atomic_bites", "Atomic Bites"
        );

        displayRestaurantOption(
                4, "poke_pantry", "Poké Pantry"
        );

        displayRestaurantOption(
                5, "the_great_hall", "The Great Hall"
        );

        System.out.println("0. Exit");

        System.out.print("\nChoose a restaurant (0-5): ");
    }

    private void displayRestaurantOption(
            int optionNumber,
            String restaurantId,
            String restaurantName) {

        boolean available = menus.containsKey(restaurantId);

        System.out.println(
                optionNumber + ". " + restaurantName
                        + (available ? "" : " [Coming Soon]")
        );
    }

    private int readInt() {

        while (true) {

            String input = scanner.nextLine();

            try {

                return Integer.parseInt(input.trim());

            } catch (NumberFormatException e) {

                System.out.print(
                        "Please enter a valid number: "
                );
            }
        }
    }
}