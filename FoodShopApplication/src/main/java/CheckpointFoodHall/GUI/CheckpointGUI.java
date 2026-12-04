package CheckpointFoodHall.GUI;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

import CheckpointFoodHall.RestaurantMenuLoader;
import CheckpointFoodHall.Models.RestaurantMenu;

import java.util.LinkedHashMap;
import java.util.Map;

public class CheckpointGUI {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            try {

                UIManager.setLookAndFeel(
                        UIManager.getCrossPlatformLookAndFeelClassName()
                );

            } catch (Exception e) {

                System.out.println(
                        "Unable to initialize Look and Feel."
                );
            }

            Map<String, RestaurantMenu> menus =
                    new LinkedHashMap<>();

            registerMenu(
                    menus,
                    "crafting_table_menu.json"
            );

            registerMenu(
                    menus,
                    "night_city_noodles_menu.json"
            );

            registerMenu(
                    menus,
                    "atomic_bites_menu.json"
            );

            registerMenu(menus,
                    "poke_pantry_menu.json"
            );

            CheckpointFrame frame =
                    new CheckpointFrame(menus);

            frame.setVisible(true);
        });
    }

    private static void registerMenu(
            Map<String, RestaurantMenu> menus,
            String fileName) {

        RestaurantMenu menu =
                RestaurantMenuLoader.loadMenu(fileName);

        menus.put(
                menu.getRestaurant().getId(),
                menu
        );
    }
}