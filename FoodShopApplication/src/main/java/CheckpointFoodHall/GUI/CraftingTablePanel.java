package CheckpointFoodHall.GUI;

import CheckpointFoodHall.Menu.MenuItem;
import CheckpointFoodHall.Models.CraftingTableMenu;
import CheckpointFoodHall.Models.Order;
import CheckpointFoodHall.Models.OrderItem;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.util.LinkedHashMap;
import java.util.Map;

public class CraftingTablePanel extends JPanel {

    private static final Color EMERALD =
            new Color(130, 173, 100);

    private static final Color GRADIENT_START =
            new Color(32, 61, 43);

    private static final Color GRADIENT_MIDDLE =
            CheckpointTheme.BACKGROUND;

    private static final Color GRADIENT_END =
            new Color(57, 43, 26);

    private static final int MAX_CONTENT_WIDTH = 1100;

    private final CheckpointFrame frame;
    private final CraftingTableMenu menu;
    private final Order order;

    private final Map<String, JButton> categoryButtons =
            new LinkedHashMap<>();

    private JPanel menuContent;
    private JPanel storefrontContent;
    private ResponsiveImagePanel restaurantArtwork;

    private JButton loadoutButton;

    private String activeCategory = "ALL";

    public CraftingTablePanel(
            CheckpointFrame frame,
            CraftingTableMenu menu) {

        this.frame = frame;
        this.menu = menu;
        this.order = frame.getOrder();

        setLayout(new BorderLayout());

        setBackground(CheckpointTheme.BACKGROUND);

        add(createNavigationBar(), BorderLayout.NORTH);

        add(createMainContent(), BorderLayout.CENTER);

        displayCategory("ALL");

        refreshLoadoutButton();
    }

    // Navigation

    private JPanel createNavigationBar() {

        JPanel navigation = new JPanel(
                new BorderLayout(20, 0)
        );

        navigation.setBackground(
                CheckpointTheme.SURFACE
        );

        navigation.setBorder(
                new EmptyBorder(18, 30, 18, 30)
        );

        JButton backButton =
                CheckpointTheme.createButton(
                        "Return to Checkpoint"
                );

        backButton.setBackground(
                CheckpointTheme.SURFACE_LIGHT
        );

        backButton.setForeground(
                CheckpointTheme.TEXT
        );

        backButton.addActionListener(
                e -> frame.showScreen("HOME")
        );

        JLabel logo = CheckpointTheme.createLabel(
                "CHECKPOINT",
                new Font("Segoe UI", Font.BOLD, 24)
        );

        logo.setForeground(CheckpointTheme.GOLD);

        logo.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        loadoutButton = CheckpointTheme.createButton(
                "Loadout (0)"
        );

        loadoutButton.addActionListener(
                e -> frame.showScreen("LOADOUT")
        );

        navigation.add(backButton, BorderLayout.WEST);

        navigation.add(logo, BorderLayout.CENTER);

        navigation.add(
                loadoutButton,
                BorderLayout.EAST
        );

        return navigation;
    }

    // Scrollable storefront

    private JScrollPane createMainContent() {

        storefrontContent = new JPanel();

        storefrontContent.setLayout(
                new BoxLayout(
                        storefrontContent,
                        BoxLayout.Y_AXIS
                )
        );

        storefrontContent.setOpaque(false);

        storefrontContent.setBorder(
                new EmptyBorder(25, 30, 30, 30)
        );

        storefrontContent.add(
                createRestaurantBanner()
        );

        storefrontContent.add(
                Box.createVerticalStrut(25)
        );

        storefrontContent.add(
                createRestaurantInformation()
        );

        storefrontContent.add(
                Box.createVerticalStrut(25)
        );

        storefrontContent.add(
                createCategoryNavigation()
        );

        storefrontContent.add(
                Box.createVerticalStrut(25)
        );

        menuContent = new JPanel();

        menuContent.setLayout(
                new BoxLayout(
                        menuContent,
                        BoxLayout.Y_AXIS
                )
        );

        menuContent.setOpaque(false);

        menuContent.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        storefrontContent.add(menuContent);

        storefrontContent.add(
                Box.createVerticalStrut(20)
        );

        storefrontContent.add(
                createRestaurantFooter()
        );

        GradientPanel centeredContent = new GradientPanel(
                GRADIENT_START,
                GRADIENT_MIDDLE,
                GRADIENT_END
        );

        centeredContent.setLayout(
                new GridBagLayout()
        );

        GridBagConstraints constraints =
                new GridBagConstraints();

        constraints.gridx = 0;
        constraints.gridy = 0;
        constraints.weightx = 1.0;
        constraints.weighty = 1.0;

        constraints.anchor =
                GridBagConstraints.NORTH;

        constraints.fill =
                GridBagConstraints.NONE;

        centeredContent.add(
                storefrontContent,
                constraints
        );

        JScrollPane scrollPane =
                new JScrollPane(centeredContent);

        scrollPane.setBorder(null);

        scrollPane.setHorizontalScrollBarPolicy(
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
        );

        scrollPane.getVerticalScrollBar()
                .setUnitIncrement(20);

        scrollPane.getViewport().setBackground(
                CheckpointTheme.BACKGROUND
        );

        scrollPane.getViewport().addComponentListener(
                new ComponentAdapter() {

                    @Override
                    public void componentResized(
                            ComponentEvent e) {

                        updateStorefrontSize(
                                scrollPane.getViewport()
                                        .getWidth()
                        );
                    }
                }
        );

        return scrollPane;
    }

    // Responsive storefront dimensions

    private void updateStorefrontSize(
            int viewportWidth) {

        if (viewportWidth <= 0) {
            return;
        }

        int contentWidth = Math.min(
                MAX_CONTENT_WIDTH,
                viewportWidth
        );

        int artworkWidth = Math.max(
                1,
                contentWidth - 60
        );

        int artworkHeight = (int) Math.round(
                artworkWidth * 9.0 / 16.0
        );

        restaurantArtwork.setPreferredSize(
                new Dimension(
                        artworkWidth,
                        artworkHeight
                )
        );

        // Recalculate the natural content height
        // instead of fixing the entire panel height.

        storefrontContent.setPreferredSize(null);

        Dimension naturalSize =
                storefrontContent.getPreferredSize();

        storefrontContent.setPreferredSize(
                new Dimension(
                        contentWidth,
                        naturalSize.height
                )
        );

        storefrontContent.revalidate();

        storefrontContent.repaint();
    }

    // Restaurant hero artwork

    private JPanel createRestaurantBanner() {

        JPanel banner = new JPanel(
                new BorderLayout()
        );

        banner.setBackground(
                CheckpointTheme.SURFACE
        );

        banner.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        restaurantArtwork =
                new ResponsiveImagePanel(
                        "/images/restaurants/"
                                + "crafting_table.jpg"
                );

        restaurantArtwork.setPreferredSize(
                new Dimension(800, 450)
        );

        if (!restaurantArtwork.hasImage()) {

            restaurantArtwork.setLayout(
                    new BorderLayout()
            );

            JLabel fallback =
                    CheckpointTheme.createLabel(
                            "THE CRAFTING TABLE",
                            CheckpointTheme.TITLE_FONT
                    );

            fallback.setForeground(EMERALD);

            fallback.setHorizontalAlignment(
                    SwingConstants.CENTER
            );

            restaurantArtwork.add(
                    fallback,
                    BorderLayout.CENTER
            );
        }

        JPanel accent = new JPanel();

        accent.setBackground(EMERALD);

        accent.setPreferredSize(
                new Dimension(0, 4)
        );

        banner.add(
                restaurantArtwork,
                BorderLayout.CENTER
        );

        banner.add(accent, BorderLayout.SOUTH);

        return banner;
    }

    // Restaurant identity

    private JPanel createRestaurantInformation() {

        JPanel information = new JPanel();

        information.setLayout(
                new BoxLayout(
                        information,
                        BoxLayout.Y_AXIS
                )
        );

        information.setOpaque(false);

        information.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        JLabel name = CheckpointTheme.createLabel(
                "The Crafting Table",
                new Font("Segoe UI", Font.BOLD, 36)
        );

        JLabel tagline = CheckpointTheme.createLabel(
                "AN ADVENTURER'S EATERY",
                new Font("Segoe UI", Font.BOLD, 14)
        );

        tagline.setForeground(EMERALD);

        JLabel description =
                CheckpointTheme.createLabel(
                        "Crafted for hungry adventurers.",
                        CheckpointTheme.BODY_FONT
                );

        description.setForeground(
                CheckpointTheme.MUTED_TEXT
        );

        JLabel status = CheckpointTheme.createLabel(
                "NOW SERVING  |  Minecraft-inspired cuisine",
                new Font("Segoe UI", Font.BOLD, 13)
        );

        status.setForeground(EMERALD);

        information.add(name);

        information.add(Box.createVerticalStrut(8));

        information.add(tagline);

        information.add(Box.createVerticalStrut(12));

        information.add(description);

        information.add(Box.createVerticalStrut(10));

        information.add(status);

        return information;
    }

    // Menu category navigation


    private JPanel createCategoryNavigation() {

        JPanel navigation = new JPanel(
                new GridLayout(1, 5, 10, 0)
        );

        navigation.setOpaque(false);
        navigation.setAlignmentX(Component.LEFT_ALIGNMENT);

        navigation.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 48)
        );

        navigation.add(createCategoryButton("All", "ALL"));
        navigation.add(createCategoryButton("Mains", "MAIN"));
        navigation.add(createCategoryButton("Sides", "SIDE"));
        navigation.add(createCategoryButton("Desserts", "DESSERT"));
        navigation.add(createCategoryButton("Drinks", "DRINK"));

        return navigation;
    }


    private JButton createCategoryButton(
            String label,
            String category) {

        JButton button =
                CheckpointTheme.createButton(label);

        button.addActionListener(
                e -> displayCategory(category)
        );

        categoryButtons.put(category, button);

        return button;
    }

    private void refreshCategoryButtons() {

        for (Map.Entry<String, JButton> entry
                : categoryButtons.entrySet()) {

            boolean selected =
                    entry.getKey().equals(
                            activeCategory
                    );

            JButton button = entry.getValue();

            button.setBackground(
                    selected
                            ? EMERALD
                            : CheckpointTheme.SURFACE_LIGHT
            );

            button.setForeground(
                    selected
                            ? CheckpointTheme.BACKGROUND
                            : CheckpointTheme.TEXT
            );
        }
    }

    // Display selected menu category

    private void displayCategory(String category) {

        activeCategory = category;

        refreshCategoryButtons();

        menuContent.removeAll();

        switch (category) {

            case "MAIN":
                addMenuSection(
                        "MAIN",
                        "Main Dishes",
                        "Fuel your next adventure."
                );
                break;

            case "SIDE":
                addMenuSection(
                        "SIDE",
                        "Side Dishes",
                        "The perfect companions to your meal."
                );
                break;

            case "DESSERT":
                addMenuSection(
                        "DESSERT",
                        "Desserts",
                        "A sweet reward for every adventurer."
                );
                break;

            case "DRINK":
                addMenuSection(
                        "DRINK",
                        "Drinks & Beverages",
                        "Refresh yourself before your next adventure."
                );
                break;

            default:
                addMenuSection(
                        "MAIN",
                        "Main Dishes",
                        "Fuel your next adventure."
                );

                addMenuSection(
                        "SIDE",
                        "Side Dishes",
                        "The perfect companions to your meal."
                );

                addMenuSection(
                        "DESSERT",
                        "Desserts",
                        "A sweet reward for every adventurer."
                );

                addMenuSection(
                        "DRINK",
                        "Drinks & Beverages",
                        "Refresh yourself before your next adventure."
                );
                break;
        }

        JViewport viewport = (JViewport)
                SwingUtilities.getAncestorOfClass(
                        JViewport.class,
                        menuContent
                );

        if (viewport != null) {
            updateStorefrontSize(viewport.getWidth());
        }

        menuContent.revalidate();
        menuContent.repaint();
    }

    // Menu section

    private void addMenuSection(
            String category,
            String title,
            String subtitle) {

        JPanel heading = new JPanel();

        heading.setLayout(
                new BoxLayout(
                        heading,
                        BoxLayout.Y_AXIS
                )
        );

        heading.setOpaque(false);

        heading.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        JLabel sectionTitle =
                CheckpointTheme.createLabel(
                        title,
                        CheckpointTheme.HEADING_FONT
                );

        sectionTitle.setForeground(EMERALD);

        JLabel sectionSubtitle =
                CheckpointTheme.createLabel(
                        subtitle,
                        CheckpointTheme.BODY_FONT
                );

        sectionSubtitle.setForeground(
                CheckpointTheme.MUTED_TEXT
        );

        heading.add(sectionTitle);

        heading.add(Box.createVerticalStrut(6));

        heading.add(sectionSubtitle);

        menuContent.add(heading);

        menuContent.add(Box.createVerticalStrut(15));

        boolean foundItems = false;

        for (MenuItem item : menu.getMenuItems()) {

            if (!item.isAvailable()) {
                continue;
            }

            if (!category.equalsIgnoreCase(
                    item.getMenuCategory())) {

                continue;
            }

            menuContent.add(createItemCard(item));

            menuContent.add(
                    Box.createVerticalStrut(12)
            );

            foundItems = true;
        }

        if (!foundItems) {

            JLabel emptyLabel =
                    CheckpointTheme.createLabel(
                            "No items currently available.",
                            CheckpointTheme.BODY_FONT
                    );

            emptyLabel.setForeground(
                    CheckpointTheme.MUTED_TEXT
            );

            emptyLabel.setAlignmentX(
                    Component.LEFT_ALIGNMENT
            );

            menuContent.add(emptyLabel);
        }

        menuContent.add(Box.createVerticalStrut(20));
    }

    // Individual food card

    private JPanel createItemCard(MenuItem item) {

        JPanel card = new JPanel(
                new BorderLayout(20, 0)
        );

        card.setBackground(
                CheckpointTheme.SURFACE
        );

        card.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        card.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                CheckpointTheme.SURFACE_LIGHT
                        ),
                        new EmptyBorder(18, 20, 18, 20)
                )
        );

        // Food information

        JPanel information = new JPanel();

        information.setLayout(
                new BoxLayout(
                        information,
                        BoxLayout.Y_AXIS
                )
        );

        information.setOpaque(false);

        JLabel name = CheckpointTheme.createLabel(
                item.getName(),
                CheckpointTheme.HEADING_FONT
        );

        JLabel price = CheckpointTheme.createLabel(
                "$" + item.getBasePrice(),
                new Font("Segoe UI", Font.BOLD, 18)
        );

        price.setForeground(CheckpointTheme.GOLD);

        JTextArea description = new JTextArea(
                item.getDescription()
        );

        description.setFont(
                CheckpointTheme.BODY_FONT
        );

        description.setForeground(
                CheckpointTheme.MUTED_TEXT
        );

        description.setOpaque(false);

        description.setEditable(false);

        description.setFocusable(false);

        description.setLineWrap(true);

        description.setWrapStyleWord(true);

        description.setRows(3);

        description.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        information.add(name);

        information.add(Box.createVerticalStrut(8));

        information.add(price);

        information.add(Box.createVerticalStrut(10));

        information.add(description);

        if (item.getCustomizations() != null
                && !item.getCustomizations().isEmpty()) {

            JLabel customizable =
                    CheckpointTheme.createLabel(
                            "CUSTOMIZABLE",
                            new Font(
                                    "Segoe UI",
                                    Font.BOLD,
                                    12
                            )
                    );

            customizable.setForeground(EMERALD);

            information.add(
                    Box.createVerticalStrut(8)
            );

            information.add(customizable);
        }

        information.add(Box.createVerticalStrut(12));

        JButton addButton =
                CheckpointTheme.createButton(
                        "+ Add to Loadout"
                );

        addButton.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        addButton.addActionListener(
                e -> customizeAndAdd(item)
        );

        information.add(addButton);

        card.add(
                information,
                BorderLayout.CENTER
        );

        // Food artwork

        JPanel imageWrapper = new JPanel(
                new GridBagLayout()
        );

        imageWrapper.setOpaque(false);

        ResponsiveImagePanel foodArtwork =
                new ResponsiveImagePanel(
                        "/images/food/crafting_table/"
                                + item.getId()
                                + ".jpg"
                );

        foodArtwork.setPreferredSize(
                new Dimension(220, 176)
        );

        foodArtwork.setBackground(
                CheckpointTheme.SURFACE_LIGHT
        );

        if (!foodArtwork.hasImage()) {

            foodArtwork.setLayout(
                    new BorderLayout()
            );

            JLabel placeholder =
                    CheckpointTheme.createLabel(
                            "Artwork Coming Soon",
                            new Font(
                                    "Segoe UI",
                                    Font.PLAIN,
                                    12
                            )
                    );

            placeholder.setForeground(
                    CheckpointTheme.MUTED_TEXT
            );

            placeholder.setHorizontalAlignment(
                    SwingConstants.CENTER
            );

            foodArtwork.add(
                    placeholder,
                    BorderLayout.CENTER
            );
        }

        imageWrapper.add(foodArtwork);

        card.add(imageWrapper, BorderLayout.EAST);

        card.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        card.getPreferredSize().height
                )
        );

        return card;
    }

    // Restaurant footer

    private JPanel createRestaurantFooter() {

        JPanel footer = new JPanel();

        footer.setLayout(
                new BoxLayout(
                        footer,
                        BoxLayout.Y_AXIS
                )
        );

        footer.setBackground(
                CheckpointTheme.SURFACE
        );

        footer.setBorder(
                new EmptyBorder(25, 20, 25, 20)
        );

        footer.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        JLabel title = CheckpointTheme.createLabel(
                "THE CRAFTING TABLE",
                CheckpointTheme.HEADING_FONT
        );

        title.setForeground(EMERALD);

        title.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        JLabel tagline = CheckpointTheme.createLabel(
                "Every great adventure begins with a good meal.",
                CheckpointTheme.BODY_FONT
        );

        tagline.setForeground(
                CheckpointTheme.MUTED_TEXT
        );

        tagline.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        footer.add(title);

        footer.add(Box.createVerticalStrut(8));

        footer.add(tagline);

        return footer;
    }

    // Existing customization and ordering logic

    private void customizeAndAdd(MenuItem item) {

        CustomizationDialog dialog =
                new CustomizationDialog(
                        frame,
                        item
                );

        dialog.setVisible(true);

        OrderItem result = dialog.getResult();

        if (result == null) {
            return;
        }

        order.addItem(
                result.getMenuItem(),
                result.getQuantity(),
                result.getSelectedCustomizations()
        );

        refreshLoadoutButton();
    }

    // Shared Loadout count

    public void refreshLoadoutButton() {

        loadoutButton.setText(
                "Loadout ("
                        + order.getTotalQuantity()
                        + ")"
        );
    }
}