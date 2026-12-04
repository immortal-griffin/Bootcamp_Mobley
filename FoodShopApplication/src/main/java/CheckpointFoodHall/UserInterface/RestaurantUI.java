package CheckpointFoodHall.UserInterface;

import CheckpointFoodHall.Models.RestaurantMenu;
import CheckpointFoodHall.Menu.MenuItem;
import CheckpointFoodHall.Models.OrderItem;
import CheckpointFoodHall.Models.CustomizationGroup;
import CheckpointFoodHall.Models.CustomizationOption;
import CheckpointFoodHall.Models.Order;
import CheckpointFoodHall.Models.Receipt;
import CheckpointFoodHall.Services.CheckoutService;
import CheckpointFoodHall.Services.ReceiptPrinter;
import CheckpointFoodHall.Services.ReceiptFileManager;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Locale;
import java.util.Scanner;

public class RestaurantUI {

    private final Scanner scanner;
    private final RestaurantMenu menu;
    private final Order order;
    private final List<OrderItem> loadout;
    private final CheckoutService checkoutService = new CheckoutService();
    private final ReceiptPrinter receiptPrinter = new ReceiptPrinter();
    private final ReceiptFileManager receiptFileManager = new ReceiptFileManager();

    public RestaurantUI(Scanner scanner,
                           RestaurantMenu menu,
                           Order order) {

        this.scanner = scanner;
        this.menu = menu;
        this.order = order;
        this.loadout = order.getItems();
    }

    public void start() {

        boolean browsing = true;

        while (browsing) {

            System.out.println("\n==================================");
            System.out.println("       " + menu.getRestaurant().getName().toUpperCase(Locale.ROOT));
            System.out.println("==================================");
            System.out.println("1. Main Dishes");
            System.out.println("2. Side Dishes");
            System.out.println("3. Desserts");
            System.out.println("4. Drinks & Beverages");
            System.out.println("5. View Full Menu");
            System.out.println("6. View Loadout");
            System.out.println("7. Checkout");
            System.out.println("0. Return to Checkpoint");

            int choice = readInt("\nChoose an option: ");

            switch (choice) {

                case 1:
                    selectFromCategory("MAIN", "MAIN ITEMS");
                    break;

                case 2:
                    selectFromCategory("SIDE", "SIDES");
                    break;

                case 3:
                    selectFromCategory("DESSERT", "DESSERTS");
                    break;

                case 4:
                    displayDrinks();
                    break;

                case 5:
                    displayFullMenu();
                    break;

                case 6:
                    displayLoadout();
                    break;

                case 7:
                    checkout();
                    break;

                case 0:
                    browsing = false;
                    break;

                default:
                    System.out.println("Invalid selection.");
                    break;
            }
        }
    }

    private void selectFromCategory(String category, String title) {

        List<MenuItem> availableItems = new ArrayList<>();

        System.out.println("\n========== " + title + " ==========");

        for (MenuItem item : menu.getMenuItems()) {

            if (item.isAvailable()
                    && item.getMenuCategory().equalsIgnoreCase(category)) {

                availableItems.add(item);

                System.out.println(
                        (availableItems.size()) + ". "
                                + item.getName()
                                + " - $" + item.getBasePrice()
                );

                System.out.println("   " + item.getDescription());
            }
        }

        if (availableItems.isEmpty()) {
            System.out.println("No items are currently available.");
            return;
        }

        System.out.println("0. Return");

        int choice = readInt("\nSelect an item: ");

        if (choice == 0) {
            return;
        }

        if (choice < 1 || choice > availableItems.size()) {
            System.out.println("Invalid selection.");
            return;
        }

        MenuItem selectedItem = availableItems.get(choice - 1);

        Map<String, List<CustomizationOption>> selectedCustomizations =
                customizeItem(selectedItem);

        int quantity;

        do {
            quantity = readInt("\nEnter quantity: ");

            if (quantity <= 0) {
                System.out.println("Quantity must be at least 1.");
            }

        } while (quantity <= 0);

        addToLoadout(selectedItem, quantity, selectedCustomizations);
    }

    private Map<String, List<CustomizationOption>> customizeItem(
            MenuItem item) {

        Map<String, List<CustomizationOption>> selections = new HashMap<>();

        List<CustomizationGroup> groups = item.getCustomizations();

        if (groups == null || groups.isEmpty()) {
            return selections;
        }

        System.out.println("\n========== CUSTOMIZE YOUR ITEM ==========");
        System.out.println(item.getName());

        for (CustomizationGroup group : groups) {

            List<CustomizationOption> availableOptions = group.getChoices();

            if (availableOptions == null || availableOptions.isEmpty()) {
                continue;
            }

            List<CustomizationOption> selectedOptions = new ArrayList<>();

            boolean singleSelection =
                    group.getSelectionMode().equalsIgnoreCase("SINGLE");

            int minimumSelections = group.isRequired() ? 1 : 0;

            int maximumSelections = singleSelection
                    ? 1 : availableOptions.size();

            System.out.println("\n--- " + group.getName() + " ---");

            for (int i = 0; i < availableOptions.size(); i++) {

                CustomizationOption option = availableOptions.get(i);

                System.out.println(
                        (i + 1) + ". " + option.getName()
                                + " (+$" + option.getPriceAdjustment() + ")"
                );
            }

            while (selectedOptions.size() < maximumSelections) {

                if (!singleSelection) {
                    System.out.println(
                            "\nSelect an option, or enter 0 when finished."
                    );
                }

                if (selectedOptions.size() >= minimumSelections) {
                    System.out.println("0. Continue");
                }

                int choice = readInt("Your selection: ");

                if (choice == 0) {

                    if (selectedOptions.size() >= minimumSelections) {
                        break;
                    }

                    System.out.println("Please make a selection first.");
                    continue;
                }

                if (choice < 1 || choice > availableOptions.size()) {
                    System.out.println("Invalid selection.");
                    continue;
                }

                CustomizationOption selectedOption =
                        availableOptions.get(choice - 1);

                if (selectedOptions.contains(selectedOption)) {
                    System.out.println("Already selected!");
                    continue;
                }

                selectedOptions.add(selectedOption);

                System.out.println(selectedOption.getName() + " selected.");

                if (singleSelection) {
                    break;
                }
            }

            if (!selectedOptions.isEmpty()) {
                selections.put(group.getName(), selectedOptions);
            }
        }

        return selections;
    }

    private void addToLoadout(
            MenuItem item,
            int quantity,
            Map<String, List<CustomizationOption>> customizations) {

        order.addItem(
                menu.getRestaurant(),
                item,
                quantity,
                customizations
        );

        System.out.println(
                "\n" + quantity + " x " + item.getName()
                        + " added to your Loadout!"
        );
    }

    private void displayLoadout() {

        while (true) {

            System.out.println("\n========== YOUR LOADOUT ==========");

            if (loadout.isEmpty()) {
                System.out.println("Your Loadout is currently empty.");
                return;
            }

            for (int i = 0; i < loadout.size(); i++) {

                OrderItem item = loadout.get(i);

                System.out.println("\n" + (i + 1) + ". "
                        + item.getMenuItem().getName());

                System.out.println(
                        "Restaurant: " + item.getRestaurantName()
                );

                System.out.println("Quantity: " + item.getQuantity());
                System.out.println("Unit Price: $" + item.getUnitPrice());

                for (Map.Entry<String, List<CustomizationOption>> entry
                        : item.getSelectedCustomizations().entrySet()) {

                    System.out.println("  " + entry.getKey() + ":");

                    for (CustomizationOption option : entry.getValue()) {
                        System.out.println("    - " + option.getName());
                    }
                }

                System.out.println("Subtotal: $" + item.getSubtotal());

            }

            System.out.println("\n----------------------------------");
            System.out.println("ORDER SUBTOTAL: $" + order.getTotal());
            System.out.println("==================================");

            System.out.println("1. Increase Quantity");
            System.out.println("2. Decrease Quantity");
            System.out.println("3. Edit Customizations");
            System.out.println("4. Remove Item");
            System.out.println("0. Return to Restaurant Menu");

            int choice = readInt("\nChoose an option: ");

            switch (choice) {

                case 1:
                    increaseQuantity();
                    break;

                case 2:
                    decreaseQuantity();
                    break;

                case 3:
                    editCustomizations();
                    break;

                case 4:
                    removeFromLoadout();
                    break;

                case 0:
                    return;

                default:
                    System.out.println("Invalid selection.");
                    break;
            }
        }
    }

    private OrderItem selectLoadoutItem() {

        System.out.println("\n========== SELECT AN ITEM ==========");

        for (int i = 0; i < loadout.size(); i++) {

            OrderItem item = loadout.get(i);

            System.out.println((i + 1) + ". "
                    + item.getMenuItem().getName()
                    + " (Quantity: " + item.getQuantity()
                    + ", Subtotal: $" + item.getSubtotal() + ")");

            // Display the originating restaurant
            System.out.println(
                    "   Restaurant: " + item.getRestaurantName()
            );

            for (List<CustomizationOption> options
                    : item.getSelectedCustomizations().values()) {

                for (CustomizationOption option : options) {
                    System.out.println("   - " + option.getName());
                }
            }
        }

        System.out.println("0. Cancel");

        while (true) {

            int choice = readInt("\nSelect an item: ");

            if (choice == 0) {
                return null;
            }

            if (choice >= 1 && choice <= loadout.size()) {
                return loadout.get(choice - 1);
            }

            System.out.println("Invalid selection.");
        }
    }

    private void increaseQuantity() {

        OrderItem item = selectLoadoutItem();

        if (item == null) {
            return;
        }

        item.setQuantity(item.getQuantity() + 1);

        System.out.println("\nQuantity increased for "
                + item.getMenuItem().getName() + ".");
    }

    private void decreaseQuantity() {

        OrderItem item = selectLoadoutItem();

        if (item == null) {
            return;
        }

        if (item.getQuantity() <= 1) {

            loadout.remove(item);

            System.out.println("\n"
                    + item.getMenuItem().getName()
                    + " removed from your Loadout.");

        } else {

            item.setQuantity(item.getQuantity() - 1);

            System.out.println("\nQuantity decreased for "
                    + item.getMenuItem().getName() + ".");
        }
    }

    private void editCustomizations() {

        OrderItem item = selectLoadoutItem();

        if (item == null) {
            return;
        }

        List<CustomizationGroup> groups =
                item.getMenuItem().getCustomizations();

        if (groups == null || groups.isEmpty()) {

            System.out.println(
                    "\nThis item has no available customizations."
            );

            return;
        }

        Map<String, List<CustomizationOption>> newCustomizations =
                customizeItem(item.getMenuItem());

        for (OrderItem otherItem : loadout) {

            if (otherItem == item) {
                continue;
            }

            if (otherItem.canMergeWith(
                    item.getRestaurant(),
                    item.getMenuItem(),
                    newCustomizations)) {

                otherItem.setQuantity(
                        Math.addExact(
                                otherItem.getQuantity(),
                                item.getQuantity()
                        )
                );

                loadout.remove(item);

                System.out.println(
                        "\nMatching items combined in your Loadout!"
                );

                return;
            }
        }

        item.setSelectedCustomizations(newCustomizations);

        System.out.println(
                "\nCustomizations successfully updated!"
        );
    }

    private void removeFromLoadout() {

        OrderItem item = selectLoadoutItem();

        if (item == null) {
            return;
        }

        System.out.println("\nRemove "
                + item.getQuantity() + " x "
                + item.getMenuItem().getName() + "?");

        System.out.println("1. Confirm");
        System.out.println("0. Cancel");

        int choice = readInt("Your selection: ");

        if (choice == 1) {

            loadout.remove(item);

            System.out.println("\nItem removed from your Loadout.");

        } else {

            System.out.println("\nRemoval cancelled.");
        }
    }

    private void displayFullMenu() {

        System.out.println("\n========== FULL MENU ==========");

        String[] categories = {"MAIN", "SIDE", "DESSERT", "DRINK"};
        String[] titles = {"MAIN ITEMS", "SIDES", "DESSERTS", "DRINKS & BEVERAGES"};

        for (int i = 0; i < categories.length; i++) {

            System.out.println("\n--- " + titles[i] + " ---");

            for (MenuItem item : menu.getMenuItems()) {

                if (item.isAvailable()
                        && item.getMenuCategory()
                        .equalsIgnoreCase(categories[i])) {

                    System.out.println(
                            item.getName() + " - $" + item.getBasePrice()
                    );

                    System.out.println("  " + item.getDescription());
                }
            }
        }
    }

    private int readInt(String prompt) {

        while (true) {

            System.out.print(prompt);

            String input = scanner.nextLine();

            try {
                return Integer.parseInt(input.trim());

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private void checkout() {

        if (!checkoutService.canCheckout(order)) {

            System.out.println(
                    "\nYour Loadout is empty. Add items before checking out."
            );

            return;
        }

        System.out.println("\n========================================");
        System.out.println("            CHECKPOINT CHECKOUT");
        System.out.println("========================================");

        for (OrderItem item : order.getItems()) {

            System.out.println("\nRestaurant: " + item.getRestaurantName());

            System.out.println(
                    item.getQuantity() + " x "
                            + item.getMenuItem().getName()
                            + " - $" + item.getSubtotal()
            );

            for (Map.Entry<String, List<CustomizationOption>> entry
                    : item.getSelectedCustomizations().entrySet()) {

                System.out.println("   " + entry.getKey() + ":");

                for (CustomizationOption option : entry.getValue()) {
                    System.out.println("     - " + option.getName());
                }
            }
        }

        System.out.println("----------------------------------------");

        for (Map.Entry<String, List<OrderItem>> entry
                : order.getItemsByRestaurant().entrySet()) {

            System.out.println(
                    entry.getValue().get(0).getRestaurantName()
                            + " subtotal: $"
                            + order.getRestaurantSubtotal(entry.getKey())
            );
        }

        System.out.println("Restaurants: " + order.getRestaurantCount());
        System.out.println("Total Items: " + order.getTotalQuantity());
        System.out.println("ORDER TOTAL: $" + order.getTotal());

        System.out.println("----------------------------------------");

        while (true) {

            System.out.println("1. Confirm Order");
            System.out.println("0. Return to Restaurant Menu");

            int choice = readInt("\nChoose an option: ");

            switch (choice) {

                case 1:

                    Receipt receipt = checkoutService.completeOrder(order);

                    receiptPrinter.printReceipt(receipt);

                    try {

                        Path savedReceipt =
                                receiptFileManager.saveReceipt(receipt);

                        System.out.println(
                                "\nReceipt saved to: "
                                        + savedReceipt.toAbsolutePath()
                        );

                    } catch (IOException e) {

                        System.out.println(
                                "\nOrder completed, but the receipt could not be saved."
                        );

                        System.out.println("Error: " + e.getMessage());
                    }

                    System.out.println("\nYour order has been completed!");

                    return;
                case 0:

                    System.out.println("\nCheckout cancelled.");

                    return;

                default:

                    System.out.println("Invalid selection.");
            }
        }
    }

    private void displayDrinks() {

        selectFromCategory(
                "DRINK",
                "DRINKS & BEVERAGES"
        );
    }
}
