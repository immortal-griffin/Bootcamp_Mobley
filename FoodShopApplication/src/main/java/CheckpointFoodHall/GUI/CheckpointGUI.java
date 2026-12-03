package CheckpointFoodHall.GUI;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

import CheckpointFoodHall.RestaurantMenuLoader;
import CheckpointFoodHall.Models.RestaurantMenu;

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

            RestaurantMenu menu = RestaurantMenuLoader.loadMenu(
                    "crafting_table_menu.json"
            );

            CheckpointFrame frame = new CheckpointFrame(menu);

            frame.setVisible(true);
        });
    }
}