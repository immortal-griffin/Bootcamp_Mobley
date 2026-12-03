package CheckpointFoodHall.GUI;

import CheckpointFoodHall.Models.CraftingTableMenu;

import javax.swing.*;
import java.awt.*;
import CheckpointFoodHall.Models.Order;

public class CheckpointFrame extends JFrame {

    private final CardLayout cardLayout;
    private final JPanel contentPanel;
    private final Order order = new Order();
    private HomePanel homePanel;
    private CraftingTablePanel craftingTablePanel;
    private LoadoutPanel loadoutPanel;

    public CheckpointFrame(CraftingTableMenu menu) {

        setTitle("Checkpoint | Refuel for your next adventure");

        setSize(1200, 800);
        setMinimumSize(new Dimension(950, 650));

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);

        contentPanel.setBackground(CheckpointTheme.BACKGROUND);

        setContentPane(contentPanel);

        initializeScreens(menu);
    }

    public Order getOrder() {
        return order;
    }

    private void initializeScreens(CraftingTableMenu menu) {

        homePanel = new HomePanel(this);

        craftingTablePanel =
                new CraftingTablePanel(this, menu);

        loadoutPanel = new LoadoutPanel(this);

        addScreen("HOME", homePanel);

        addScreen("CRAFTING_TABLE", craftingTablePanel);

        addScreen("LOADOUT", loadoutPanel);

        showScreen("HOME");
    }

    public void addScreen(String name, JPanel panel) {

        contentPanel.add(panel, name);
    }

    public void showScreen(String name) {

        if ("LOADOUT".equals(name)) {

            loadoutPanel.refreshLoadout();

        } else if ("CRAFTING_TABLE".equals(name)) {

            craftingTablePanel.refreshLoadoutButton();

        } else if ("HOME".equals(name)) {

            homePanel.refreshLoadoutButton();
        }

        cardLayout.show(contentPanel, name);
    }
}