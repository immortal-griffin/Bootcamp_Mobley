package CheckpointFoodHall.GUI;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class HomePanel extends JPanel {

    private final CheckpointFrame frame;

    private JPanel restaurantGrid;
    private JTextField searchField;
    private JButton loadoutButton;

    private final String[] restaurantIds = {
            "the_crafting_table",
            "night_city_noodles",
            "atomic_bites",
            "poke_pantry",
            "the_great_hall"
    };

    private final String[] restaurantNames = {
            "The Crafting Table",
            "Night City Noodles",
            "Atomic Bites",
            "Poké Pantry",
            "The Great Hall"
    };

    private final String[] restaurantDescriptions = {
            "Crafted for hungry adventurers.",
            "Fuel for the streets of tomorrow.",
            "Comfort food for the end of the world.",
            "Delicious discoveries await.",
            "Keeping your colony well fed."
    };

    private final String[] restaurantThemes = {
            "Minecraft-inspired cuisine",
            "Cyberpunk-inspired street food",
            "Fallout-inspired comfort food",
            "Pokémon-inspired cuisine",
            "Oxygen Not Included-inspired cuisine"
    };

    private final String[] restaurantImages = {
            "crafting_table.jpg",
            "night_city_noodles.jpg",
            "atomic_bites.jpg",
            "poke_pantry.jpg",
            "great_hall.jpg"
    };

    private final Color[] restaurantColors = {
            new Color(75, 130, 82),
            new Color(180, 65, 155),
            new Color(194, 151, 63),
            new Color(215, 110, 120),
            new Color(65, 145, 175)
    };

    public HomePanel(CheckpointFrame frame) {

        this.frame = frame;

        setLayout(new BorderLayout());

        setBackground(CheckpointTheme.BACKGROUND);

        add(createNavigationBar(), BorderLayout.NORTH);

        add(createMainContent(), BorderLayout.CENTER);

        refreshRestaurants();

        refreshLoadoutButton();
    }

    private static final int MAX_CONTENT_WIDTH = 1200;
    private static final int CARD_GAP = 20;

    // Navigation bar

    private JPanel createNavigationBar() {

        JPanel navigation = new JPanel(
                new BorderLayout(25, 0)
        );

        navigation.setBackground(
                CheckpointTheme.SURFACE
        );

        navigation.setBorder(
                new EmptyBorder(18, 30, 18, 30)
        );

        JLabel logo = CheckpointTheme.createLabel(
                "CHECKPOINT",
                new Font("Segoe UI", Font.BOLD, 24)
        );

        logo.setForeground(CheckpointTheme.GOLD);

        navigation.add(logo, BorderLayout.WEST);

        JPanel searchPanel = new JPanel(
                new BorderLayout(10, 0)
        );

        searchPanel.setBackground(
                CheckpointTheme.SURFACE_LIGHT
        );

        searchPanel.setBorder(
                new EmptyBorder(8, 15, 8, 15)
        );

        JLabel searchLabel = CheckpointTheme.createLabel(
                "Search",
                CheckpointTheme.BODY_FONT
        );

        searchLabel.setForeground(
                CheckpointTheme.MUTED_TEXT
        );

        searchField = new JTextField();

        searchField.setFont(
                CheckpointTheme.BODY_FONT
        );

        searchField.setBackground(
                CheckpointTheme.SURFACE_LIGHT
        );

        searchField.setForeground(
                CheckpointTheme.TEXT
        );

        searchField.setCaretColor(
                CheckpointTheme.GOLD
        );

        searchField.setBorder(null);

        searchField.setToolTipText(
                "Find your next meal..."
        );

        searchField.getDocument().addDocumentListener(
                new DocumentListener() {

                    @Override
                    public void insertUpdate(DocumentEvent e) {
                        refreshRestaurants();
                    }

                    @Override
                    public void removeUpdate(DocumentEvent e) {
                        refreshRestaurants();
                    }

                    @Override
                    public void changedUpdate(DocumentEvent e) {
                        refreshRestaurants();
                    }
                }
        );

        searchPanel.add(searchLabel, BorderLayout.WEST);

        searchPanel.add(searchField, BorderLayout.CENTER);

        navigation.add(searchPanel, BorderLayout.CENTER);

        loadoutButton = CheckpointTheme.createButton(
                "Loadout (0)"
        );

        loadoutButton.addActionListener(
                e -> frame.showScreen("LOADOUT")
        );

        navigation.add(
                loadoutButton,
                BorderLayout.EAST
        );

        return navigation;
    }

    // Scrollable marketplace content

    private JScrollPane createMainContent() {

        JPanel content = new JPanel();

        content.setLayout(
                new BoxLayout(content, BoxLayout.Y_AXIS)
        );

        content.setBackground(
                CheckpointTheme.BACKGROUND
        );

        content.setBorder(
                new EmptyBorder(25, 30, 30, 30)
        );

        content.add(createHeroBanner());

        content.add(Box.createVerticalStrut(30));

        content.add(createSectionHeading());

        content.add(Box.createVerticalStrut(20));

        restaurantGrid = new JPanel();

        restaurantGrid.setLayout(
                new BoxLayout(
                        restaurantGrid,
                        BoxLayout.Y_AXIS
                )
        );

        restaurantGrid.setBackground(
                CheckpointTheme.BACKGROUND
        );

        restaurantGrid.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        content.add(restaurantGrid);

        content.add(Box.createVerticalStrut(25));

        content.add(createFooter());

        JPanel centeredContent = new JPanel(
                new GridBagLayout()
        );

        centeredContent.setBackground(
                CheckpointTheme.BACKGROUND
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
                GridBagConstraints.HORIZONTAL;

        centeredContent.add(content, constraints);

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
                new java.awt.event.ComponentAdapter() {

                    @Override
                    public void componentResized(
                            java.awt.event.ComponentEvent e) {

                        refreshRestaurants();
                    }
                }
        );

        return scrollPane;
    }

    // Official Checkpoint welcome banner

    private JPanel createHeroBanner() {

        JPanel banner = new JPanel();

        banner.setLayout(
                new BoxLayout(banner, BoxLayout.Y_AXIS)
        );

        banner.setBackground(
                CheckpointTheme.SURFACE
        );

        banner.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                CheckpointTheme.GOLD,
                                1
                        ),
                        new EmptyBorder(20, 20, 25, 20)
                )
        );

        banner.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        banner.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 450)
        );

        ImageIcon logoImage = ImageManager.loadFitImage(
                "/images/branding/checkpoint_logo.png",
                800,
                340
        );

        if (logoImage != null) {

            JLabel imageLabel = new JLabel(logoImage);

            imageLabel.setAlignmentX(
                    Component.CENTER_ALIGNMENT
            );

            banner.add(imageLabel);

        } else {

            JLabel fallback = CheckpointTheme.createLabel(
                    "CHECKPOINT FOOD HALL",
                    new Font("Segoe UI", Font.BOLD, 38)
            );

            fallback.setForeground(
                    CheckpointTheme.GOLD
            );

            fallback.setAlignmentX(
                    Component.CENTER_ALIGNMENT
            );

            banner.add(Box.createVerticalStrut(35));

            banner.add(fallback);

            banner.add(Box.createVerticalStrut(35));
        }

        banner.add(Box.createVerticalStrut(12));

        JLabel tagline = CheckpointTheme.createLabel(
                "Refuel for your next adventure.",
                CheckpointTheme.HEADING_FONT
        );

        tagline.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        banner.add(tagline);

        banner.add(Box.createVerticalStrut(8));

        JLabel subtitle = CheckpointTheme.createLabel(
                "FIVE WORLDS. ONE DESTINATION.",
                new Font("Segoe UI", Font.BOLD, 12)
        );

        subtitle.setForeground(
                CheckpointTheme.GOLD
        );

        subtitle.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        banner.add(subtitle);

        return banner;
    }

    // Restaurant section heading

    private JPanel createSectionHeading() {

        JPanel heading = new JPanel();

        heading.setLayout(
                new BoxLayout(heading, BoxLayout.Y_AXIS)
        );

        heading.setOpaque(false);

        heading.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        JLabel title = CheckpointTheme.createLabel(
                "Choose Your World",
                CheckpointTheme.TITLE_FONT
        );

        JLabel subtitle = CheckpointTheme.createLabel(
                "Five unique destinations. Endless possibilities.",
                CheckpointTheme.BODY_FONT
        );

        subtitle.setForeground(
                CheckpointTheme.MUTED_TEXT
        );

        heading.add(title);

        heading.add(Box.createVerticalStrut(6));

        heading.add(subtitle);

        return heading;
    }

    // Live restaurant filtering and grid layout

    private void refreshRestaurants() {

        if (restaurantGrid == null) {
            return;
        }

        restaurantGrid.removeAll();

        String search = searchField.getText()
                .trim()
                .toLowerCase(Locale.ROOT);

        List<Integer> visibleRestaurants =
                new ArrayList<>();

        for (int i = 0; i < restaurantNames.length; i++) {

            String searchableText = (
                    restaurantNames[i] + " "
                            + restaurantDescriptions[i] + " "
                            + restaurantThemes[i]
            ).toLowerCase(Locale.ROOT);

            if (searchableText.contains(search)) {

                visibleRestaurants.add(i);
            }
        }

        if (visibleRestaurants.isEmpty()) {

            JLabel noResults = CheckpointTheme.createLabel(
                    "No restaurants match your search.",
                    CheckpointTheme.BODY_FONT
            );

            noResults.setForeground(
                    CheckpointTheme.MUTED_TEXT
            );

            noResults.setAlignmentX(
                    Component.CENTER_ALIGNMENT
            );

            restaurantGrid.add(noResults);

        } else {

            JViewport viewport = (JViewport)
                    SwingUtilities.getAncestorOfClass(
                            JViewport.class,
                            restaurantGrid
                    );

            int availableWidth = viewport != null
                    ? viewport.getWidth() - 60
                    : frame.getWidth() - 80;

            int contentWidth = Math.min(
                    MAX_CONTENT_WIDTH,
                    Math.max(320, availableWidth)
            );

            int cardWidth =
                    (contentWidth - CARD_GAP) / 2;

            for (int i = 0;
                 i < visibleRestaurants.size();
                 i += 2) {

                JPanel row = new JPanel(
                        new FlowLayout(
                                FlowLayout.CENTER,
                                CARD_GAP,
                                0
                        )
                );

                row.setOpaque(false);

                row.setAlignmentX(
                        Component.LEFT_ALIGNMENT
                );

                JPanel firstCard = createRestaurantCard(
                        visibleRestaurants.get(i),
                        cardWidth
                );

                row.add(firstCard);

                if (i + 1 < visibleRestaurants.size()) {

                    JPanel secondCard = createRestaurantCard(
                            visibleRestaurants.get(i + 1),
                            cardWidth
                    );

                    row.add(secondCard);
                }

                int rowHeight =
                        firstCard.getPreferredSize().height;

                row.setPreferredSize(
                        new Dimension(
                                contentWidth + CARD_GAP,
                                rowHeight
                        )
                );

                row.setMaximumSize(
                        new Dimension(
                                Integer.MAX_VALUE,
                                rowHeight
                        )
                );

                restaurantGrid.add(row);

                restaurantGrid.add(
                        Box.createVerticalStrut(CARD_GAP)
                );
            }
        }

        restaurantGrid.revalidate();

        restaurantGrid.repaint();
    }

    // Individual restaurant cards

    private JPanel createRestaurantCard(
            int index,
            int cardWidth) {

        String restaurantId = restaurantIds[index];
        boolean available = frame.isRestaurantAvailable(restaurantId);

        JPanel card = new JPanel(
                new BorderLayout()
        );

        card.setBackground(
                CheckpointTheme.SURFACE
        );

        card.setBorder(
                BorderFactory.createLineBorder(
                        CheckpointTheme.SURFACE_LIGHT
                )
        );

        int imageWidth = cardWidth - 2;

        int imageHeight = (int) Math.round(
                imageWidth * 9.0 / 16.0
        );

        // Responsive restaurant artwork

        JPanel imageContainer = new JPanel(
                new BorderLayout()
        );

        imageContainer.setBackground(
                CheckpointTheme.SURFACE
        );

        ResponsiveImagePanel artwork =
                new ResponsiveImagePanel(
                        "/images/restaurants/"
                                + restaurantImages[index]
                );

        artwork.setPreferredSize(
                new Dimension(
                        imageWidth,
                        imageHeight
                )
        );

        if (!artwork.hasImage()) {

            artwork.setLayout(new BorderLayout());

            JLabel placeholder =
                    CheckpointTheme.createLabel(
                            restaurantNames[index],
                            CheckpointTheme.HEADING_FONT
                    );

            placeholder.setHorizontalAlignment(
                    SwingConstants.CENTER
            );

            artwork.add(
                    placeholder,
                    BorderLayout.CENTER
            );
        }

        imageContainer.add(
                artwork,
                BorderLayout.CENTER
        );

        // Restaurant accent strip

        JPanel accent = new JPanel();

        accent.setBackground(
                restaurantColors[index]
        );

        accent.setPreferredSize(
                new Dimension(0, 4)
        );

        imageContainer.add(
                accent,
                BorderLayout.SOUTH
        );

        card.add(
                imageContainer,
                BorderLayout.NORTH
        );

        // Restaurant information

        JPanel information = new JPanel();

        information.setLayout(
                new BoxLayout(
                        information,
                        BoxLayout.Y_AXIS
                )
        );

        information.setBackground(
                CheckpointTheme.SURFACE
        );

        information.setBorder(
                new EmptyBorder(18, 20, 20, 20)
        );

        JLabel name = CheckpointTheme.createLabel(
                restaurantNames[index],
                CheckpointTheme.HEADING_FONT
        );

        JLabel status = CheckpointTheme.createLabel(
                available
                        ? "NOW SERVING"
                        : "COMING SOON",
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        12
                )
        );

        status.setForeground(
                available
                        ? CheckpointTheme.SUCCESS
                        : CheckpointTheme.MUTED_TEXT
        );

        JLabel description =
                CheckpointTheme.createLabel(
                        "<html>"
                                + restaurantDescriptions[index]
                                + "</html>",
                        CheckpointTheme.BODY_FONT
                );

        JLabel theme = CheckpointTheme.createLabel(
                restaurantThemes[index],
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        12
                )
        );

        theme.setForeground(
                CheckpointTheme.MUTED_TEXT
        );

        information.add(name);

        information.add(Box.createVerticalStrut(6));

        information.add(status);

        information.add(Box.createVerticalStrut(12));

        information.add(description);

        information.add(Box.createVerticalStrut(5));

        information.add(theme);

        information.add(Box.createVerticalStrut(18));

        // Restaurant navigation

        JButton viewMenuButton =
                CheckpointTheme.createButton(
                        available
                                ? "Explore Menu"
                                : "Coming Soon"
                );

        viewMenuButton.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        if (available) {

            viewMenuButton.addActionListener(
                    e -> frame.openRestaurant(restaurantId)
            );

        } else {

            viewMenuButton.setEnabled(false);

            viewMenuButton.setBackground(
                    CheckpointTheme.SURFACE_LIGHT
            );
        }

        information.add(viewMenuButton);

        card.add(
                information,
                BorderLayout.CENTER
        );

        card.setPreferredSize(
                new Dimension(
                        cardWidth,
                        imageHeight + 224
                )
        );

        return card;
    }

    // Marketplace footer

    private JPanel createFooter() {

        JPanel footer = new JPanel();

        footer.setLayout(
                new BoxLayout(footer, BoxLayout.Y_AXIS)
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
                "CHECKPOINT FOOD HALL",
                CheckpointTheme.HEADING_FONT
        );

        title.setForeground(
                CheckpointTheme.GOLD
        );

        title.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        JLabel tagline = CheckpointTheme.createLabel(
                "Every adventure deserves a checkpoint.",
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

    // Shared Loadout count

    public void refreshLoadoutButton() {

        loadoutButton.setText(
                "Loadout ("
                        + frame.getOrder().getTotalQuantity()
                        + ")"
        );
    }
}
