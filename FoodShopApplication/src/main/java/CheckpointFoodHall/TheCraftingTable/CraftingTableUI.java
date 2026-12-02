package CheckpointFoodHall.TheCraftingTable;

import CheckpointFoodHall.Models.CraftingTableMenu;
import CheckpointFoodHall.Menu.MenuItem;
import CheckpointFoodHall.Models.OrderItem;
import CheckpointFoodHall.Models.CustomizationGroup;
import CheckpointFoodHall.Models.CustomizationOption;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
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

        // Clear the leftover newline from the main menu input.
        scanner.nextLine();

        boolean browsing = true;

        while (browsing) {

            System.out.println("\n==================================");
            System.out.println("       THE CRAFTING TABLE");
            System.out.println("==================================");
            System.out.println("1. Main Items");
            System.out.println("2. Sides");
            System.out.println("3. Desserts");
            System.out.println("4. View Full Menu");
            System.out.println("5. View Loadout");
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
                    displayFullMenu();
                    break;

                case 5:
                    displayLoadout();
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

        for (OrderItem orderItem : loadout) {

            if (orderItem.getMenuItem().getId().equals(item.getId())
                    && orderItem.hasSameCustomizations(customizations)) {

                orderItem.setQuantity(orderItem.getQuantity() + quantity);

                System.out.println(
                        "\nAdded " + quantity + " more "
                                + item.getName() + " to your Loadout!"
                );

                return;
            }
        }

        loadout.add(new OrderItem(item, quantity, customizations));

        System.out.println(
                "\n" + quantity + " x " + item.getName()
                        + " added to your Loadout!"
        );
    }

    private void displayLoadout() {

        System.out.println("\n========== YOUR LOADOUT ==========");

        if (loadout.isEmpty()) {
            System.out.println("Your Loadout is currently empty.");
            return;
        }

        BigDecimal total = BigDecimal.ZERO;

        for (OrderItem item : loadout) {

            System.out.println("\n" + item.getMenuItem().getName());
            System.out.println("Quantity: " + item.getQuantity());

            System.out.println(
                    "Unit Price: $" + item.getUnitPrice()
            );

            for (Map.Entry<String, List<CustomizationOption>> entry
                    : item.getSelectedCustomizations().entrySet()) {

                System.out.println("  " + entry.getKey() + ":");

                for (CustomizationOption option : entry.getValue()) {
                    System.out.println("    - " + option.getName());
                }
            }

            System.out.println("Subtotal: $" + item.getSubtotal());

            total = total.add(item.getSubtotal());
        }

        System.out.println("\n----------------------------------");
        System.out.println("ORDER SUBTOTAL: $" + total);
        System.out.println("==================================");
    }

    private void displayFullMenu() {

        System.out.println("\n========== FULL MENU ==========");

        String[] categories = {"MAIN", "SIDE", "DESSERT"};
        String[] titles = {"MAIN ITEMS", "SIDES", "DESSERTS"};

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
}