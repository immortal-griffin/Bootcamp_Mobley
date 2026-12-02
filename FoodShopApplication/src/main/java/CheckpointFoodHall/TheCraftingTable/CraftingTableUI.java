package CheckpointFoodHall.TheCraftingTable;

import CheckpointFoodHall.Models.CraftingTableMenu;
import CheckpointFoodHall.Menu.MenuItem;
import CheckpointFoodHall.Models.OrderItem;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CraftingTableUI {

    private Scanner scanner;
    private CraftingTableMenu menu;
    private List<OrderItem> loadout = new ArrayList<>();

    public CraftingTableUI(Scanner scanner, CraftingTableMenu menu) {
        this.scanner = scanner;
        this.menu = menu;
    }

    public void start() {

        boolean browsing = true;

        System.out.println("\n==================================");
        System.out.println("       THE CRAFTING TABLE");
        System.out.println("==================================");
        System.out.println("Welcome, adventurer!");

        while (browsing) {

            displayMenu();

            int choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    displayMainItems();
                    break;

                case 2:
                    displaySides();
                    break;

                case 3:
                    displayDesserts();
                    break;

                case 4:
                    displayFullMenu();
                    break;

                case 5:
                    displayLoadout();
                    break;

                case 0:
                    System.out.println("\nReturning to Checkpoint...");
                    browsing = false;
                    break;

                default:
                    System.out.println("\nInvalid selection. Please choose 0-5.");
                    break;
            }
        }
    }

    private void displayMenu() {

        System.out.println("\nWhat would you like to do?");

        System.out.println("1. Main Items");
        System.out.println("2. Sides");
        System.out.println("3. Desserts");
        System.out.println("4. View Full Menu");
        System.out.println("5. View Loadout");
        System.out.println("0. Return to Checkpoint");

        System.out.print("\nChoose an option: ");
    }

    private void displayMainItems() {
        displayCategory("MAIN", "MAIN ITEMS");
    }

    private void displaySides() {
        displayCategory("SIDE", "SIDES");
    }

    private void displayDesserts() {
        displayCategory("DESSERT", "DESSERTS");
    }

    private void displayCategory(String category, String heading) {

        List<MenuItem> availableItems = new ArrayList<>();

        System.out.println("\n==================================");
        System.out.println("           " + heading);
        System.out.println("==================================");

        int itemNumber = 1;

        for (MenuItem item : menu.getMenuItems()) {

            if (item.isAvailable()
                    && category.equalsIgnoreCase(item.getMenuCategory())) {

                availableItems.add(item);

                System.out.println("\n" + itemNumber + ". "
                        + item.getName().toUpperCase());

                System.out.println("   " + item.getDescription());

                System.out.printf("   Price: $%.2f%n",
                        item.getBasePrice().doubleValue());

                System.out.println("----------------------------------");

                itemNumber++;
            }
        }

        if (availableItems.isEmpty()) {
            System.out.println("\nNo items are currently available.");
            return;
        }

        System.out.println("\n0. Return to Menu");
        System.out.print("\nSelect an item to add to your Loadout: ");

        int selection = scanner.nextInt();

        if (selection == 0) {
            return;
        }

        if (selection < 1 || selection > availableItems.size()) {
            System.out.println("\nInvalid item selection.");
            return;
        }

        MenuItem selectedItem = availableItems.get(selection - 1);

        System.out.print("Enter quantity: ");
        int quantity = scanner.nextInt();

        if (quantity <= 0) {
            System.out.println("\nPlease enter a quantity greater than zero.");
            return;
        }

        addToLoadout(selectedItem, quantity);
    }

    private void addToLoadout(MenuItem menuItem, int quantity) {

        for (OrderItem orderItem : loadout) {

            if (orderItem.getMenuItem().getId()
                    .equals(menuItem.getId())) {

                orderItem.setQuantity(
                        orderItem.getQuantity() + quantity
                );

                System.out.println("\nAdded " + quantity + " more "
                        + menuItem.getName() + " to your Loadout!");

                return;
            }
        }

        loadout.add(new OrderItem(menuItem, quantity));

        System.out.println("\n" + menuItem.getName()
                + " added to your Loadout!");
    }

    private void displayLoadout() {

        System.out.println("\n==================================");
        System.out.println("             YOUR LOADOUT");
        System.out.println("==================================");

        if (loadout.isEmpty()) {
            System.out.println("\nYour Loadout is currently empty.");
            return;
        }

        BigDecimal total = BigDecimal.ZERO;

        for (OrderItem orderItem : loadout) {

            MenuItem item = orderItem.getMenuItem();

            System.out.println("\n" + item.getName());

            System.out.println("   Quantity: " + orderItem.getQuantity());

            System.out.printf("   Unit Price: $%.2f%n",
                    item.getBasePrice().doubleValue());

            System.out.printf("   Subtotal: $%.2f%n",
                    orderItem.getSubtotal().doubleValue());

            total = total.add(orderItem.getSubtotal());
        }

        System.out.println("\n----------------------------------");

        System.out.printf("ORDER SUBTOTAL: $%.2f%n",
                total.doubleValue());

        System.out.println("==================================");
    }

    private void displayFullMenu() {

        System.out.println("\n==================================");
        System.out.println("       THE CRAFTING TABLE");
        System.out.println("           FULL MENU");
        System.out.println("==================================");

        displayMainItems();
        displaySides();
        displayDesserts();

        System.out.println("\n==================================");
        System.out.println("       END OF MENU");
        System.out.println("==================================");
    }
}