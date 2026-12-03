package CheckpointFoodHall.GUI;

import CheckpointFoodHall.Models.CustomizationOption;
import CheckpointFoodHall.Models.Order;
import CheckpointFoodHall.Models.OrderItem;
import CheckpointFoodHall.Models.Receipt;
import CheckpointFoodHall.Services.CheckoutService;
import CheckpointFoodHall.Services.ReceiptFileManager;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

public class LoadoutPanel extends JPanel {

    private static final Color ACCENT = CheckpointTheme.GOLD;

    private static final Color REMOVE_COLOR =
            new Color(217, 130, 130);

    private static final int MAX_CONTENT_WIDTH = 1050;

    private final CheckpointFrame frame;

    private final Order order;

    private final CheckoutService checkoutService =
            new CheckoutService();

    private final ReceiptFileManager receiptFileManager =
            new ReceiptFileManager();

    private final JPanel itemsPanel;

    private final JLabel totalLabel;

    private final JLabel quantityLabel;

    private final JLabel headerQuantityLabel;

    private final JButton checkoutButton;

    public LoadoutPanel(CheckpointFrame frame) {

        this.frame = frame;

        this.order = frame.getOrder();

        setLayout(new BorderLayout());

        setBackground(CheckpointTheme.BACKGROUND);

        itemsPanel = new JPanel();

        itemsPanel.setLayout(
                new BoxLayout(
                        itemsPanel,
                        BoxLayout.Y_AXIS
                )
        );

        itemsPanel.setOpaque(false);

        totalLabel = CheckpointTheme.createLabel(
                "$0.00",
                new Font("Segoe UI", Font.BOLD, 30)
        );

        totalLabel.setForeground(
                CheckpointTheme.GOLD
        );

        quantityLabel = CheckpointTheme.createLabel(
                "0 items",
                CheckpointTheme.BODY_FONT
        );

        quantityLabel.setForeground(
                CheckpointTheme.MUTED_TEXT
        );

        headerQuantityLabel =
                CheckpointTheme.createLabel(
                        "0 items",
                        CheckpointTheme.BODY_FONT
                );

        headerQuantityLabel.setForeground(
                CheckpointTheme.MUTED_TEXT
        );

        checkoutButton =
                CheckpointTheme.createButton(
                        "Proceed to Checkout"
                );

        checkoutButton.setFont(
                new Font("Segoe UI", Font.BOLD, 17)
        );

        checkoutButton.addActionListener(
                e -> checkout()
        );

        add(
                createNavigationBar(),
                BorderLayout.NORTH
        );

        add(
                createMainContent(),
                BorderLayout.CENTER
        );

        add(
                createOrderSummary(),
                BorderLayout.SOUTH
        );

        refreshLoadout();
    }

    // Top navigation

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
                        "Continue Shopping"
                );

        backButton.setBackground(
                CheckpointTheme.SURFACE_LIGHT
        );

        backButton.setForeground(
                CheckpointTheme.TEXT
        );

        backButton.addActionListener(
                e -> frame.showScreen(
                        "HOME"
                )
        );

        JLabel brand = CheckpointTheme.createLabel(
                "CHECKPOINT",
                new Font("Segoe UI", Font.BOLD, 24)
        );

        brand.setForeground(
                CheckpointTheme.GOLD
        );

        brand.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        navigation.add(
                backButton,
                BorderLayout.WEST
        );

        navigation.add(
                brand,
                BorderLayout.CENTER
        );

        navigation.add(
                Box.createHorizontalStrut(backButton.getPreferredSize().width),
                BorderLayout.EAST
        );

        return navigation;
    }

    // Scrollable main content

    private JScrollPane createMainContent() {

        GradientPanel background =
                new GradientPanel(
                        new Color(34, 36, 40),
                        CheckpointTheme.BACKGROUND,
                        new Color(43, 37, 25)
                );

        background.setLayout(
                new GridBagLayout()
        );

        JPanel content = new JPanel();

        content.setLayout(
                new BoxLayout(
                        content,
                        BoxLayout.Y_AXIS
                )
        );

        content.setOpaque(false);

        content.setBorder(
                new EmptyBorder(28, 30, 30, 30)
        );

        content.add(createLoadoutHeader());

        content.add(
                Box.createVerticalStrut(25)
        );

        content.add(itemsPanel);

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

        background.add(
                content,
                constraints
        );

        JScrollPane scrollPane =
                new JScrollPane(background);

        scrollPane.setBorder(null);

        scrollPane.setHorizontalScrollBarPolicy(
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
        );

        scrollPane.getVerticalScrollBar()
                .setUnitIncrement(20);

        scrollPane.getViewport().setBackground(
                CheckpointTheme.BACKGROUND
        );

        // Keep the Loadout centered on wide displays.

        scrollPane.getViewport()
                .addComponentListener(
                        new java.awt.event.ComponentAdapter() {

                            @Override
                            public void componentResized(
                                    java.awt.event.ComponentEvent e) {

                                int viewportWidth =
                                        scrollPane.getViewport()
                                                .getWidth();

                                int margin = Math.max(
                                        0,
                                        (viewportWidth
                                                - MAX_CONTENT_WIDTH) / 2
                                );

                                constraints.insets =
                                        new Insets(
                                                0,
                                                margin,
                                                0,
                                                margin
                                        );

                                ((GridBagLayout)
                                        background.getLayout())
                                        .setConstraints(
                                                content,
                                                constraints
                                        );

                                background.revalidate();

                                background.repaint();
                            }
                        }
                );

        return scrollPane;
    }

    // Loadout heading

    private JPanel createLoadoutHeader() {

        JPanel header = new JPanel();

        header.setLayout(
                new BoxLayout(
                        header,
                        BoxLayout.Y_AXIS
                )
        );

        header.setOpaque(false);

        header.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        JLabel title = CheckpointTheme.createLabel(
                "Your Loadout",
                new Font("Segoe UI", Font.BOLD, 36)
        );

        title.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        JLabel subtitle =
                CheckpointTheme.createLabel(
                        "Prepare for your next adventure.",
                        CheckpointTheme.BODY_FONT
                );

        subtitle.setForeground(
                CheckpointTheme.MUTED_TEXT
        );

        subtitle.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        JPanel restaurantRow = new JPanel(
                new BorderLayout()
        );

        restaurantRow.setOpaque(false);

        restaurantRow.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        JLabel restaurant =
                CheckpointTheme.createLabel(
                        "ALL RESTAURANTS",
                        new Font("Segoe UI", Font.BOLD, 15)
                );

        restaurant.setForeground(ACCENT);

        restaurantRow.add(
                restaurant,
                BorderLayout.WEST
        );

        restaurantRow.add(
                headerQuantityLabel,
                BorderLayout.EAST
        );

        header.add(title);

        header.add(
                Box.createVerticalStrut(8)
        );

        header.add(subtitle);

        header.add(
                Box.createVerticalStrut(22)
        );

        header.add(restaurantRow);

        return header;
    }

    // Restaurant grouping and subtotal

    private JPanel createRestaurantHeading(String restaurantId, String restaurantName) {
        JPanel heading = new JPanel(new BorderLayout(16, 8));
        heading.setBackground(CheckpointTheme.SURFACE);
        heading.setAlignmentX(Component.LEFT_ALIGNMENT);
        heading.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 3, 0, 0, ACCENT),
                new EmptyBorder(14, 16, 14, 16)
        ));

        JLabel name = CheckpointTheme.createLabel(
                restaurantName, CheckpointTheme.HEADING_FONT);
        name.setForeground(ACCENT);

        int quantity = order.getRestaurantQuantity(restaurantId);
        JLabel count = CheckpointTheme.createLabel(
                quantity + (quantity == 1 ? " item" : " items"),
                CheckpointTheme.BODY_FONT);
        count.setForeground(CheckpointTheme.MUTED_TEXT);

        JLabel subtotal = CheckpointTheme.createLabel(
                "Subtotal: " + formatPrice(order.getRestaurantSubtotal(restaurantId)),
                CheckpointTheme.BODY_FONT);
        subtotal.setForeground(CheckpointTheme.GOLD);

        heading.add(name, BorderLayout.WEST);
        heading.add(count, BorderLayout.SOUTH);
        heading.add(subtotal, BorderLayout.EAST);
        heading.setMaximumSize(new Dimension(
                Integer.MAX_VALUE, heading.getPreferredSize().height));
        return heading;
    }

    private String getFoodArtworkPath(OrderItem item) {
        String folder = switch (item.getRestaurantId()) {
            case "the_crafting_table" -> "crafting_table";
            case "night_city_noodles" -> "night_city_noodles";
            case "atomic_bites" -> "atomic_bites";
            case "poke_pantry" -> "poke_pantry";
            case "the_great_hall" -> "great_hall";
            default -> item.getRestaurantId();
        };
        return "/images/food/" + folder + "/" + item.getMenuItem().getId() + ".jpg";
    }

    // Individual order item card

    private JPanel createOrderItemCard(
            OrderItem item) {

        JPanel card = new JPanel(
                new BorderLayout(0, 18)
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
                        new EmptyBorder(20, 20, 20, 20)
                )
        );

        JPanel details = new JPanel(
                new BorderLayout(20, 0)
        );

        details.setOpaque(false);

        JPanel information = new JPanel();

        information.setLayout(
                new BoxLayout(
                        information,
                        BoxLayout.Y_AXIS
                )
        );

        information.setOpaque(false);

        JLabel name = CheckpointTheme.createLabel(
                item.getMenuItem().getName(),
                CheckpointTheme.HEADING_FONT
        );

        name.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        JLabel unitPrice =
                CheckpointTheme.createLabel(
                        formatPrice(item.getUnitPrice())
                                + " each",
                        CheckpointTheme.BODY_FONT
                );

        unitPrice.setForeground(
                CheckpointTheme.GOLD
        );

        unitPrice.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        information.add(name);

        information.add(
                Box.createVerticalStrut(8)
        );

        information.add(unitPrice);

        information.add(
                Box.createVerticalStrut(12)
        );

        information.add(
                createCustomizationDetails(item)
        );

        ResponsiveImagePanel artwork =
                new ResponsiveImagePanel(
                        getFoodArtworkPath(item)
                );

        artwork.setPreferredSize(
                new Dimension(180, 135)
        );

        artwork.setBackground(
                CheckpointTheme.SURFACE_LIGHT
        );

        details.add(
                information,
                BorderLayout.CENTER
        );

        if (artwork.hasImage()) {

            JPanel imageWrapper = new JPanel(
                    new GridBagLayout()
            );

            imageWrapper.setOpaque(false);

            imageWrapper.add(artwork);

            details.add(
                    imageWrapper,
                    BorderLayout.EAST
            );
        }

        JPanel bottom = new JPanel(
                new BorderLayout(15, 12)
        );

        bottom.setOpaque(false);

        JSeparator separator = new JSeparator();

        separator.setForeground(
                CheckpointTheme.SURFACE_LIGHT
        );

        bottom.add(
                separator,
                BorderLayout.NORTH
        );

        bottom.add(
                createItemActions(item),
                BorderLayout.CENTER
        );

        JPanel subtotalPanel = new JPanel();

        subtotalPanel.setLayout(
                new BoxLayout(
                        subtotalPanel,
                        BoxLayout.Y_AXIS
                )
        );

        subtotalPanel.setOpaque(false);

        JLabel subtotalTitle =
                CheckpointTheme.createLabel(
                        "ITEM TOTAL",
                        new Font(
                                "Segoe UI",
                                Font.BOLD,
                                11
                        )
                );

        subtotalTitle.setForeground(
                CheckpointTheme.MUTED_TEXT
        );

        subtotalTitle.setAlignmentX(
                Component.RIGHT_ALIGNMENT
        );

        JLabel subtotal =
                CheckpointTheme.createLabel(
                        formatPrice(item.getSubtotal()),
                        new Font(
                                "Segoe UI",
                                Font.BOLD,
                                24
                        )
                );

        subtotal.setForeground(
                CheckpointTheme.GOLD
        );

        subtotal.setAlignmentX(
                Component.RIGHT_ALIGNMENT
        );

        subtotalPanel.add(subtotalTitle);

        subtotalPanel.add(subtotal);

        bottom.add(
                subtotalPanel,
                BorderLayout.EAST
        );

        card.add(
                details,
                BorderLayout.CENTER
        );

        card.add(
                bottom,
                BorderLayout.SOUTH
        );

        card.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        card.getPreferredSize().height
                )
        );

        return card;
    }

    // Selected customization details

    private JPanel createCustomizationDetails(
            OrderItem item) {

        JPanel details = new JPanel();

        details.setLayout(
                new BoxLayout(
                        details,
                        BoxLayout.Y_AXIS
                )
        );

        details.setOpaque(false);

        details.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        Map<String, List<CustomizationOption>>
                selections =
                item.getSelectedCustomizations();

        if (selections == null
                || selections.isEmpty()) {

            JLabel standard =
                    CheckpointTheme.createLabel(
                            "Standard preparation",
                            CheckpointTheme.BODY_FONT
                    );

            standard.setForeground(
                    CheckpointTheme.MUTED_TEXT
            );

            standard.setAlignmentX(
                    Component.LEFT_ALIGNMENT
            );

            details.add(standard);

            return details;
        }

        for (Map.Entry<String,
                List<CustomizationOption>> entry
                : selections.entrySet()) {

            JLabel groupName =
                    CheckpointTheme.createLabel(
                            entry.getKey(),
                            new Font(
                                    "Segoe UI",
                                    Font.BOLD,
                                    13
                            )
                    );

            groupName.setForeground(ACCENT);

            groupName.setAlignmentX(
                    Component.LEFT_ALIGNMENT
            );

            details.add(groupName);

            details.add(
                    Box.createVerticalStrut(4)
            );

            for (CustomizationOption option
                    : entry.getValue()) {

                String optionText =
                        "  \u2022 " + option.getName();

                BigDecimal adjustment =
                        option.getPriceAdjustment();

                if (adjustment != null
                        && adjustment.signum() != 0) {

                    optionText +=
                            " ("
                                    + (adjustment.signum() > 0
                                    ? "+"
                                    : "-")
                                    + formatPrice(
                                    adjustment.abs()
                            )
                                    + ")";
                }

                JLabel optionLabel =
                        CheckpointTheme.createLabel(
                                optionText,
                                CheckpointTheme.BODY_FONT
                        );

                optionLabel.setForeground(
                        CheckpointTheme.MUTED_TEXT
                );

                optionLabel.setAlignmentX(
                        Component.LEFT_ALIGNMENT
                );

                details.add(optionLabel);
            }

            details.add(
                    Box.createVerticalStrut(8)
            );
        }

        return details;
    }

    // Quantity, edit and remove controls

    private JPanel createItemActions(
            OrderItem item) {

        JPanel actions = new JPanel(
                new FlowLayout(
                        FlowLayout.LEFT,
                        10,
                        0
                )
        );

        actions.setOpaque(false);

        JButton decreaseButton =
                createQuantityButton("-");

        JButton increaseButton =
                createQuantityButton("+");

        JLabel quantity =
                CheckpointTheme.createLabel(
                        String.valueOf(
                                item.getQuantity()
                        ),
                        new Font(
                                "Segoe UI",
                                Font.BOLD,
                                18
                        )
                );

        decreaseButton.addActionListener(e -> {

            if (item.getQuantity() > 1) {

                item.setQuantity(
                        item.getQuantity() - 1
                );

                refreshLoadout();

            } else {

                removeItem(item);
            }
        });

        increaseButton.addActionListener(e -> {

            if (item.getQuantity()
                    < Integer.MAX_VALUE) {

                item.setQuantity(
                        item.getQuantity() + 1
                );

                refreshLoadout();
            }
        });

        actions.add(decreaseButton);

        actions.add(quantity);

        actions.add(increaseButton);

        if (item.getMenuItem().getCustomizations()
                != null
                && !item.getMenuItem()
                .getCustomizations().isEmpty()) {

            JButton editButton =
                    CheckpointTheme.createButton(
                            "Edit"
                    );

            editButton.setBackground(
                    CheckpointTheme.SURFACE_LIGHT
            );

            editButton.setForeground(ACCENT);

            editButton.addActionListener(
                    e -> editCustomizations(item)
            );

            actions.add(editButton);
        }

        JButton removeButton =
                CheckpointTheme.createButton(
                        "Remove"
                );

        removeButton.setBackground(
                CheckpointTheme.SURFACE_LIGHT
        );

        removeButton.setForeground(
                REMOVE_COLOR
        );

        removeButton.addActionListener(
                e -> removeItem(item)
        );

        actions.add(removeButton);

        return actions;
    }

    private JButton createQuantityButton(
            String text) {

        JButton button =
                CheckpointTheme.createButton(text);

        button.setBackground(
                CheckpointTheme.SURFACE_LIGHT
        );

        button.setForeground(
                CheckpointTheme.TEXT
        );

        button.setFont(
                new Font("Segoe UI", Font.BOLD, 18)
        );

        button.setPreferredSize(
                new Dimension(44, 40)
        );

        return button;
    }

    // Empty Loadout state

    private JPanel createEmptyState() {

        JPanel empty = new JPanel();

        empty.setLayout(
                new BoxLayout(
                        empty,
                        BoxLayout.Y_AXIS
                )
        );

        empty.setBackground(
                CheckpointTheme.SURFACE
        );

        empty.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        empty.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                CheckpointTheme.SURFACE_LIGHT
                        ),
                        new EmptyBorder(45, 30, 45, 30)
                )
        );

        ImageIcon logo =
                ImageManager.loadFitImage(
                        "/images/branding/checkpoint_logo.png",
                        300,
                        170
                );

        if (logo != null) {

            JLabel logoLabel = new JLabel(logo);

            logoLabel.setAlignmentX(
                    Component.CENTER_ALIGNMENT
            );

            empty.add(logoLabel);

            empty.add(
                    Box.createVerticalStrut(20)
            );
        }

        JLabel title = CheckpointTheme.createLabel(
                "Your Loadout is empty",
                new Font("Segoe UI", Font.BOLD, 28)
        );

        title.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        JLabel message =
                CheckpointTheme.createLabel(
                        "Every great adventure begins "
                                + "with a good meal.",
                        CheckpointTheme.BODY_FONT
                );

        message.setForeground(
                CheckpointTheme.MUTED_TEXT
        );

        message.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        JButton exploreButton =
                CheckpointTheme.createButton(
                        "Explore the Marketplace"
                );

        exploreButton.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        exploreButton.addActionListener(
                e -> frame.showScreen(
                        "HOME"
                )
        );

        empty.add(title);

        empty.add(
                Box.createVerticalStrut(12)
        );

        empty.add(message);

        empty.add(
                Box.createVerticalStrut(25)
        );

        empty.add(exploreButton);

        empty.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        empty.getPreferredSize().height
                )
        );

        return empty;
    }

    // Fixed checkout footer

    private JPanel createOrderSummary() {

        JPanel footer = new JPanel(
                new BorderLayout(30, 0)
        );

        footer.setBackground(
                CheckpointTheme.SURFACE
        );

        footer.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createMatteBorder(
                                1, 0, 0, 0,
                                CheckpointTheme.GOLD
                        ),
                        new EmptyBorder(20, 30, 20, 30)
                )
        );

        JPanel information = new JPanel();

        information.setLayout(
                new BoxLayout(
                        information,
                        BoxLayout.Y_AXIS
                )
        );

        information.setOpaque(false);

        JLabel heading =
                CheckpointTheme.createLabel(
                        "ORDER SUMMARY",
                        new Font(
                                "Segoe UI",
                                Font.BOLD,
                                13
                        )
                );

        heading.setForeground(ACCENT);

        information.add(heading);

        information.add(
                Box.createVerticalStrut(8)
        );

        information.add(quantityLabel);

        JPanel totalPanel = new JPanel();

        totalPanel.setLayout(
                new BoxLayout(
                        totalPanel,
                        BoxLayout.Y_AXIS
                )
        );

        totalPanel.setOpaque(false);

        JLabel totalTitle =
                CheckpointTheme.createLabel(
                        "ORDER TOTAL",
                        new Font(
                                "Segoe UI",
                                Font.BOLD,
                                12
                        )
                );

        totalTitle.setForeground(
                CheckpointTheme.MUTED_TEXT
        );

        totalTitle.setAlignmentX(
                Component.RIGHT_ALIGNMENT
        );

        totalLabel.setAlignmentX(
                Component.RIGHT_ALIGNMENT
        );

        totalPanel.add(totalTitle);

        totalPanel.add(
                Box.createVerticalStrut(4)
        );

        totalPanel.add(totalLabel);

        JPanel checkoutPanel = new JPanel(
                new BorderLayout()
        );

        checkoutPanel.setOpaque(false);

        checkoutButton.setPreferredSize(
                new Dimension(250, 55)
        );

        checkoutPanel.add(
                checkoutButton,
                BorderLayout.CENTER
        );

        JLabel tagline =
                CheckpointTheme.createLabel(
                        "Your next adventure awaits.",
                        new Font(
                                "Segoe UI",
                                Font.PLAIN,
                                12
                        )
                );

        tagline.setForeground(
                CheckpointTheme.MUTED_TEXT
        );

        tagline.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        tagline.setBorder(
                new EmptyBorder(8, 0, 0, 0)
        );

        checkoutPanel.add(
                tagline,
                BorderLayout.SOUTH
        );

        footer.add(
                information,
                BorderLayout.WEST
        );

        footer.add(
                totalPanel,
                BorderLayout.CENTER
        );

        footer.add(
                checkoutPanel,
                BorderLayout.EAST
        );

        return footer;
    }

    // Remove an item

    private void removeItem(OrderItem item) {

        int confirmation =
                JOptionPane.showConfirmDialog(
                        frame,
                        "Remove "
                                + item.getMenuItem().getName()
                                + " from your Loadout?",
                        "Remove Item",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.QUESTION_MESSAGE
                );

        if (confirmation
                == JOptionPane.YES_OPTION) {

            order.getItems().remove(item);

            refreshLoadout();
        }
    }

    // Edit existing customizations

    private void editCustomizations(
            OrderItem item) {

        CustomizationDialog dialog =
                new CustomizationDialog(
                        frame,
                        item
                );

        dialog.setVisible(true);

        OrderItem updatedItem =
                dialog.getResult();

        if (updatedItem == null) {
            return;
        }

        int originalQuantity =
                item.getQuantity();

        order.getItems().remove(item);

        order.addItem(
                item.getRestaurant(),
                updatedItem.getMenuItem(),
                originalQuantity,
                updatedItem.getSelectedCustomizations()
        );

        refreshLoadout();
    }

    // Refresh the shared Loadout

    public void refreshLoadout() {

        itemsPanel.removeAll();

        if (order.isEmpty()) {

            itemsPanel.add(
                    createEmptyState()
            );

        } else {

            for (Map.Entry<String, List<OrderItem>> entry
                    : order.getItemsByRestaurant().entrySet()) {

                List<OrderItem> restaurantItems = entry.getValue();
                itemsPanel.add(createRestaurantHeading(
                        entry.getKey(), restaurantItems.get(0).getRestaurantName()));
                itemsPanel.add(Box.createVerticalStrut(12));

                for (OrderItem item : restaurantItems) {
                    itemsPanel.add(createOrderItemCard(item));
                    itemsPanel.add(Box.createVerticalStrut(15));
                }

                itemsPanel.add(Box.createVerticalStrut(10));
            }
        }

        int quantity =
                order.getTotalQuantity();

        String quantityText =
                quantity
                        + (quantity == 1
                        ? " item"
                        : " items");

        quantityLabel.setText(quantityText);

        int restaurantCount = order.getRestaurantCount();
        headerQuantityLabel.setText(quantityText + "  |  "
                + restaurantCount
                + (restaurantCount == 1 ? " restaurant" : " restaurants"));

        totalLabel.setText(
                formatPrice(order.getTotal())
        );

        checkoutButton.setEnabled(
                checkoutService.canCheckout(order)
        );

        itemsPanel.revalidate();

        itemsPanel.repaint();

        revalidate();

        repaint();
    }

    // Existing checkout process

    private void checkout() {

        if (!checkoutService.canCheckout(order)) {
            return;
        }

        CheckoutDialog checkoutDialog =
                new CheckoutDialog(
                        frame,
                        order
                );

        checkoutDialog.setVisible(true);

        if (!checkoutDialog.isConfirmed()) {
            return;
        }

        Receipt receipt = checkoutService.completeOrder(order);

        Path savedPath = null;

        try {

            savedPath =
                    receiptFileManager.saveReceipt(
                            receipt
                    );

        } catch (IOException exception) {

            System.err.println(
                    "Unable to save receipt: "
                            + exception.getMessage()
            );
        }

        refreshLoadout();

        ReceiptDialog receiptDialog =
                new ReceiptDialog(
                        frame,
                        receipt,
                        savedPath
                );

        receiptDialog.setVisible(true);

        frame.showScreen("HOME");
    }

    private String formatPrice(
            BigDecimal price) {

        return "$"
                + price.setScale(
                2,
                RoundingMode.HALF_UP
        ).toPlainString();
    }
}
