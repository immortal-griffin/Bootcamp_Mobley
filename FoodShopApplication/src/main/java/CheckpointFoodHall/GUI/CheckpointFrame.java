package CheckpointFoodHall.GUI;

import CheckpointFoodHall.Models.RestaurantMenu;
import CheckpointFoodHall.Models.Order;

import javax.swing.*;
import java.awt.*;
import java.util.LinkedHashMap;
import java.util.Map;

public class CheckpointFrame extends JFrame {

    private final CardLayout cardLayout;
    private final JPanel contentPanel;

    private final Order order = new Order();

    private final Map<String, RestaurantMenu> menus;

    private final Map<String, RestaurantPanel> restaurantPanels =
            new LinkedHashMap<>();

    private HomePanel homePanel;
    private LoadoutPanel loadoutPanel;

    public CheckpointFrame(Map<String, RestaurantMenu> menus) {

        this.menus = new LinkedHashMap<>(menus);

        setTitle("Checkpoint | Refuel for your next adventure");

        setSize(1200, 800);
        setMinimumSize(new Dimension(950, 650));

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);

        contentPanel.setBackground(CheckpointTheme.BACKGROUND);

        setContentPane(contentPanel);

        initializeScreens();
    }

    public Order getOrder() {

        return order;
    }

    public boolean isRestaurantAvailable(String restaurantId) {

        return menus.containsKey(restaurantId);
    }

    private void initializeScreens() {

        homePanel = new HomePanel(this);

        loadoutPanel = new LoadoutPanel(this);

        addScreen("HOME", homePanel);
        addScreen("LOADOUT", loadoutPanel);

        for (RestaurantMenu menu : menus.values()) {

            String restaurantId =
                    menu.getRestaurant().getId();

            String screenName =
                    getRestaurantScreenName(restaurantId);

            RestaurantPanel restaurantPanel =
                    new RestaurantPanel(this, menu);

            restaurantPanels.put(
                    screenName,
                    restaurantPanel
            );

            addScreen(
                    screenName,
                    restaurantPanel
            );
        }

        showScreen("HOME");
    }

    private String getRestaurantScreenName(
            String restaurantId) {

        return switch (restaurantId) {

            case "the_crafting_table" -> "CRAFTING_TABLE";

            case "night_city_noodles" -> "NIGHT_CITY_NOODLES";

            case "atomic_bites" -> "ATOMIC_BITES";

            case "poke_pantry" -> "POKE_PANTRY";

            case "the_great_hall" -> "GREAT_HALL";

            default -> restaurantId.toUpperCase(
                    java.util.Locale.ROOT
            );
        };
    }

    public void openRestaurant(String restaurantId) {

        if (!isRestaurantAvailable(restaurantId)) {
            return;
        }

        showScreen(
                getRestaurantScreenName(restaurantId)
        );
    }

    public void addScreen(String name, JPanel panel) {

        contentPanel.add(panel, name);
    }

    public void showScreen(String name) {

        if ("LOADOUT".equals(name)) {

            loadoutPanel.refreshLoadout();

        } else if ("HOME".equals(name)) {

            homePanel.refreshLoadoutButton();

        } else {

            RestaurantPanel restaurantPanel =
                    restaurantPanels.get(name);

            if (restaurantPanel != null) {

                restaurantPanel.refreshLoadoutButton();
            }
        }

        cardLayout.show(contentPanel, name);
    }
}