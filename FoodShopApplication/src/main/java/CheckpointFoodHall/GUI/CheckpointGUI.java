package CheckpointFoodHall.GUI;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

import CheckpointFoodHall.CraftingTableLoader;
import CheckpointFoodHall.Models.CraftingTableMenu;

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

            CraftingTableMenu menu = CraftingTableLoader.loadMenu();

            CheckpointFrame frame = new CheckpointFrame(menu);

            frame.setVisible(true);
        });
    }
}