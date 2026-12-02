package CheckpointFoodHall.TheCraftingTable;

import java.util.Scanner;

public class CraftingTableUI {

    private Scanner scanner;

    public CraftingTableUI(Scanner scanner) {
        this.scanner = scanner;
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
                    System.out.println("\nYour Loadout is currently empty.");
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

        System.out.println("\n==================================");
        System.out.println("           MAIN ITEMS");
        System.out.println("==================================");

        System.out.println("\n1. NETHERITE STEAK");
        System.out.println("   Grilled steak with a dark");
        System.out.println("   peppercorn crust and roasted");
        System.out.println("   garlic butter.");
        System.out.println("   Price: $19.99");

        System.out.println("\n----------------------------------");

        System.out.println("\n2. BLAZE-GRILLED CHICKEN");
        System.out.println("   Smoky chili-glazed chicken.");
        System.out.println("   Price: $14.99");

        System.out.println("\n----------------------------------");

        System.out.println("\n3. GUARDIAN'S CATCH");
        System.out.println("   Herb-crusted salmon with");
        System.out.println("   lemon butter.");
        System.out.println("   Price: $16.99");

        System.out.println("\n----------------------------------");

        System.out.println("\n4. VILLAGE HEARTH POT PIE");
        System.out.println("   Chicken, mushroom, and");
        System.out.println("   vegetable pot pie.");
        System.out.println("   Price: $13.49");

        System.out.println("\n==================================");
    }

    private void displaySides() {

        System.out.println("\n==================================");
        System.out.println("              SIDES");
        System.out.println("==================================");

        System.out.println("\n1. CRISPY CREEPER CUBES");
        System.out.println("   Crispy diced potatoes with green");
        System.out.println("   herb seasoning and garlic dip.");
        System.out.println("   Price: $4.99");

        System.out.println("\n----------------------------------");

        System.out.println("\n2. MOOSHROOM CAPS");
        System.out.println("   Stuffed mushrooms with garlic,");
        System.out.println("   herbs, and melted cheese.");
        System.out.println("   Price: $6.49");

        System.out.println("\n----------------------------------");

        System.out.println("\n3. GOLDEN CARROT MEDLEY");
        System.out.println("   Honey-roasted carrots with");
        System.out.println("   a touch of cinnamon.");
        System.out.println("   Price: $4.49");

        System.out.println("\n----------------------------------");

        System.out.println("\n4. VILLAGE BAKER'S BREAD");
        System.out.println("   Fresh garlic herb bread.");
        System.out.println("   Price: $3.49");

        System.out.println("\n==================================");
    }

    private void displayDesserts() {

        System.out.println("\n==================================");
        System.out.println("             DESSERTS");
        System.out.println("==================================");

        System.out.println("\n1. ENCHANTED GOLDEN APPLE PIE");
        System.out.println("   Warm cinnamon apple pie with");
        System.out.println("   golden caramel glaze and");
        System.out.println("   vanilla ice cream.");
        System.out.println("   Price: $8.49");

        System.out.println("\n----------------------------------");

        System.out.println("\n2. DRAGON EGG LAVA CAKE");
        System.out.println("   Dark chocolate lava cake with");
        System.out.println("   a molten center and raspberry");
        System.out.println("   sauce.");
        System.out.println("   Price: $8.99");

        System.out.println("\n----------------------------------");

        System.out.println("\n3. CHORUS FRUIT CHEESECAKE");
        System.out.println("   Vanilla cheesecake with a");
        System.out.println("   blackberry and blueberry swirl.");
        System.out.println("   Price: $7.99");

        System.out.println("\n==================================");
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