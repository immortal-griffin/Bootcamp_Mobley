package CheckpointFoodHall.GUI;

import CheckpointFoodHall.Menu.MenuItem;
import CheckpointFoodHall.RestaurantInfo;
import CheckpointFoodHall.Models.CustomizationGroup;
import CheckpointFoodHall.Models.CustomizationOption;
import CheckpointFoodHall.Models.OrderItem;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class CustomizationDialog extends JDialog {

    private static final Color EMERALD =
            new Color(130, 173, 100);

    private final RestaurantInfo restaurant;
    private final MenuItem menuItem;

    private final Map<CustomizationGroup,
            List<AbstractButton>> optionButtons =
            new LinkedHashMap<>();

    private final JLabel totalLabel;

    private final JLabel quantityLabel;

    private final JButton addButton;

    private final JButton decreaseButton;

    private final JButton increaseButton;

    private int quantity = 1;

    private boolean editing = false;

    private OrderItem result;

    // Constructor for adding a new item

    public CustomizationDialog(
            JFrame parent,
            RestaurantInfo restaurant,
            MenuItem menuItem) {

        super(parent, "Customize Your Meal", true);

        this.restaurant = restaurant;
        this.menuItem = menuItem;

        setSize(680, 850);

        setMinimumSize(new Dimension(480, 500));

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel root = new JPanel(
                new BorderLayout()
        );

        root.setBackground(
                CheckpointTheme.BACKGROUND
        );

        setContentPane(root);

        totalLabel = CheckpointTheme.createLabel(
                "$0.00",
                new Font("Segoe UI", Font.BOLD, 26)
        );

        totalLabel.setForeground(
                CheckpointTheme.GOLD
        );

        quantityLabel = CheckpointTheme.createLabel(
                "1",
                new Font("Segoe UI", Font.BOLD, 20)
        );

        decreaseButton = createQuantityButton("-");

        increaseButton = createQuantityButton("+");

        addButton = CheckpointTheme.createButton(
                "Add to Loadout"
        );

        root.add(
                createNavigationHeader(),
                BorderLayout.NORTH
        );

        root.add(
                createScrollableContent(),
                BorderLayout.CENTER
        );

        root.add(
                createFooter(),
                BorderLayout.SOUTH
        );

        decreaseButton.addActionListener(e -> {

            if (!editing && quantity > 1) {

                quantity--;

                updatePrice();
            }
        });

        increaseButton.addActionListener(e -> {

            if (!editing && quantity < 99) {

                quantity++;

                updatePrice();
            }
        });

        addButton.addActionListener(
                e -> confirmSelection()
        );

        updatePrice();

        setLocationRelativeTo(parent);
    }

    // Constructor for editing an existing item

    public CustomizationDialog(
            JFrame parent,
            OrderItem existingItem) {

        this(parent, existingItem.getRestaurant(), existingItem.getMenuItem());

        editing = true;

        setTitle("Edit Customizations");

        quantity = existingItem.getQuantity();

        Map<String, List<CustomizationOption>>
                existingSelections =
                existingItem.getSelectedCustomizations();

        for (Map.Entry<CustomizationGroup,
                List<AbstractButton>> entry
                : optionButtons.entrySet()) {

            CustomizationGroup group = entry.getKey();

            List<CustomizationOption> selectedOptions =
                    existingSelections.get(group.getName());

            if (selectedOptions == null) {
                continue;
            }

            for (AbstractButton button
                    : entry.getValue()) {

                CustomizationOption option =
                        (CustomizationOption)
                                button.getClientProperty(
                                        "option"
                                );

                boolean selected =
                        selectedOptions.stream()
                                .anyMatch(savedOption ->
                                        savedOption.getId()
                                                .equals(
                                                        option.getId()
                                                )
                                );

                if (selected) {
                    button.setSelected(true);
                }
            }
        }

        updatePrice();
    }

    // Top navigation header

    private JPanel createNavigationHeader() {

        JPanel header = new JPanel(
                new BorderLayout()
        );

        header.setBackground(
                CheckpointTheme.SURFACE
        );

        header.setBorder(
                new EmptyBorder(15, 22, 15, 22)
        );

        JLabel brand = CheckpointTheme.createLabel(
                restaurant.getName().toUpperCase(java.util.Locale.ROOT),
                new Font("Segoe UI", Font.BOLD, 14)
        );

        brand.setForeground(EMERALD);

        JButton closeButton =
                CheckpointTheme.createButton("X");

        closeButton.setBackground(
                CheckpointTheme.SURFACE_LIGHT
        );

        closeButton.setForeground(
                CheckpointTheme.TEXT
        );

        closeButton.addActionListener(
                e -> dispose()
        );

        header.add(brand, BorderLayout.WEST);

        header.add(closeButton, BorderLayout.EAST);

        return header;
    }

    // Scrollable customization content

    private JScrollPane createScrollableContent() {

        GradientPanel content = new GradientPanel(
                new Color(32, 61, 43),
                CheckpointTheme.BACKGROUND,
                new Color(57, 43, 26)
        );

        content.setLayout(
                new BoxLayout(
                        content,
                        BoxLayout.Y_AXIS
                )
        );

        content.setBorder(
                new EmptyBorder(20, 24, 24, 24)
        );

        content.add(createFoodHeader());

        content.add(Box.createVerticalStrut(22));

        List<CustomizationGroup> groups =
                menuItem.getCustomizations();

        if (groups == null || groups.isEmpty()) {

            JPanel messagePanel = new JPanel(
                    new BorderLayout()
            );

            messagePanel.setBackground(
                    CheckpointTheme.SURFACE
            );

            messagePanel.setBorder(
                    new EmptyBorder(20, 20, 20, 20)
            );

            messagePanel.setAlignmentX(
                    Component.LEFT_ALIGNMENT
            );

            JLabel message =
                    CheckpointTheme.createLabel(
                            "<html>This dish is prepared "
                                    + "as served. Choose your "
                                    + "quantity below.</html>",
                            CheckpointTheme.BODY_FONT
                    );

            message.setForeground(
                    CheckpointTheme.MUTED_TEXT
            );

            messagePanel.add(
                    message,
                    BorderLayout.CENTER
            );

            messagePanel.setMaximumSize(
                    new Dimension(
                            Integer.MAX_VALUE,
                            messagePanel
                                    .getPreferredSize().height
                    )
            );

            content.add(messagePanel);

        } else {

            for (CustomizationGroup group : groups) {

                content.add(createGroupPanel(group));

                content.add(
                        Box.createVerticalStrut(15)
                );
            }
        }

        content.add(Box.createVerticalGlue());

        JScrollPane scrollPane =
                new JScrollPane(content);

        scrollPane.setBorder(null);

        scrollPane.setHorizontalScrollBarPolicy(
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
        );

        scrollPane.getVerticalScrollBar()
                .setUnitIncrement(18);

        scrollPane.getViewport().setBackground(
                CheckpointTheme.BACKGROUND
        );

        return scrollPane;
    }

    // Food artwork and information

    private JPanel createFoodHeader() {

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

        ResponsiveImagePanel artwork =
                new ResponsiveImagePanel(
                        getFoodArtworkPath()
                );

        artwork.setPreferredSize(
                new Dimension(500, 330)
        );

        artwork.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        330
                )
        );

        artwork.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        if (artwork.hasImage()) {

            header.add(artwork);

            header.add(
                    Box.createVerticalStrut(18)
            );
        }

        JLabel name = CheckpointTheme.createLabel(
                menuItem.getName(),
                new Font("Segoe UI", Font.BOLD, 30)
        );

        name.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        JLabel price = CheckpointTheme.createLabel(
                formatPrice(menuItem.getBasePrice()),
                new Font("Segoe UI", Font.BOLD, 20)
        );

        price.setForeground(CheckpointTheme.GOLD);

        price.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        JTextArea description = new JTextArea(
                menuItem.getDescription()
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

        header.add(name);

        header.add(Box.createVerticalStrut(8));

        header.add(price);

        header.add(Box.createVerticalStrut(10));

        header.add(description);

        return header;
    }

    // Customization group card

    private JPanel createGroupPanel(
            CustomizationGroup group) {

        JPanel panel = new JPanel();

        panel.setLayout(
                new BoxLayout(
                        panel,
                        BoxLayout.Y_AXIS
                )
        );

        panel.setBackground(
                CheckpointTheme.SURFACE
        );

        panel.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        panel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                CheckpointTheme.SURFACE_LIGHT
                        ),
                        new EmptyBorder(18, 20, 18, 20)
                )
        );

        JLabel title = CheckpointTheme.createLabel(
                group.getName(),
                CheckpointTheme.HEADING_FONT
        );

        title.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        boolean singleSelection =
                "SINGLE".equalsIgnoreCase(
                        group.getSelectionMode()
                );

        String instruction =
                (group.isRequired()
                        ? "REQUIRED"
                        : "OPTIONAL")
                        + "  |  "
                        + (singleSelection
                        ? "Select one"
                        : "Select multiple");

        JLabel instructions =
                CheckpointTheme.createLabel(
                        instruction,
                        new Font(
                                "Segoe UI",
                                Font.BOLD,
                                12
                        )
                );

        instructions.setForeground(
                group.isRequired()
                        ? EMERALD
                        : CheckpointTheme.MUTED_TEXT
        );

        instructions.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        panel.add(title);

        panel.add(Box.createVerticalStrut(6));

        panel.add(instructions);

        panel.add(Box.createVerticalStrut(15));

        List<AbstractButton> buttons =
                new ArrayList<>();

        ButtonGroup radioGroup =
                singleSelection
                        ? new ButtonGroup()
                        : null;

        // Optional single-choice groups can be cleared.

        if (singleSelection && !group.isRequired()) {

            JRadioButton noneButton =
                    new JRadioButton("None");

            styleOptionButton(noneButton);

            radioGroup.add(noneButton);

            noneButton.setSelected(true);

            noneButton.addActionListener(
                    e -> updatePrice()
            );

            panel.add(
                    createOptionRow(
                            noneButton,
                            BigDecimal.ZERO
                    )
            );
        }

        if (group.getChoices() != null) {

            for (CustomizationOption option
                    : group.getChoices()) {

                AbstractButton button;

                if (singleSelection) {

                    JRadioButton radioButton =
                            new JRadioButton(
                                    option.getName()
                            );

                    radioGroup.add(radioButton);

                    button = radioButton;

                } else {

                    button = new JCheckBox(
                            option.getName()
                    );
                }

                styleOptionButton(button);

                button.putClientProperty(
                        "option",
                        option
                );

                button.addActionListener(
                        e -> updatePrice()
                );

                buttons.add(button);

                panel.add(
                        createOptionRow(
                                button,
                                option.getPriceAdjustment()
                        )
                );

                panel.add(
                        Box.createVerticalStrut(6)
                );
            }
        }

        optionButtons.put(group, buttons);

        panel.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        panel.getPreferredSize().height
                )
        );

        return panel;
    }

    // Option appearance

    private void styleOptionButton(
            AbstractButton button) {

        button.setFont(
                CheckpointTheme.BODY_FONT
        );

        button.setForeground(
                CheckpointTheme.TEXT
        );

        button.setOpaque(false);

        button.setFocusPainted(false);

        button.setCursor(
                Cursor.getPredefinedCursor(
                        Cursor.HAND_CURSOR
                )
        );
    }

    private JPanel createOptionRow(
            AbstractButton button,
            BigDecimal adjustment) {

        JPanel row = new JPanel(
                new BorderLayout(12, 0)
        );

        row.setBackground(
                CheckpointTheme.SURFACE_LIGHT
        );

        row.setBorder(
                new EmptyBorder(8, 12, 8, 12)
        );

        row.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        row.add(button, BorderLayout.CENTER);

        if (adjustment != null
                && adjustment.signum() != 0) {

            String adjustmentText =
                    (adjustment.signum() > 0
                            ? "+"
                            : "-")
                            + formatPrice(
                            adjustment.abs()
                    );

            JLabel price =
                    CheckpointTheme.createLabel(
                            adjustmentText,
                            CheckpointTheme.BODY_FONT
                    );

            price.setForeground(
                    CheckpointTheme.GOLD
            );

            row.add(price, BorderLayout.EAST);
        }

        row.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        row.getPreferredSize().height
                )
        );

        return row;
    }

    // Fixed footer

    private JPanel createFooter() {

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
                BorderFactory.createCompoundBorder(
                        BorderFactory.createMatteBorder(
                                1, 0, 0, 0,
                                CheckpointTheme.SURFACE_LIGHT
                        ),
                        new EmptyBorder(18, 24, 20, 24)
                )
        );

        JPanel summary = new JPanel(
                new BorderLayout(15, 0)
        );

        summary.setOpaque(false);

        JPanel quantityPanel = new JPanel(
                new FlowLayout(
                        FlowLayout.LEFT,
                        12,
                        0
                )
        );

        quantityPanel.setOpaque(false);

        JLabel quantityTitle =
                CheckpointTheme.createLabel(
                        "Quantity",
                        CheckpointTheme.BODY_FONT
                );

        quantityPanel.add(quantityTitle);

        quantityPanel.add(decreaseButton);

        quantityPanel.add(quantityLabel);

        quantityPanel.add(increaseButton);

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
                        "ITEM TOTAL",
                        new Font(
                                "Segoe UI",
                                Font.BOLD,
                                11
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

        totalPanel.add(totalLabel);

        summary.add(
                quantityPanel,
                BorderLayout.WEST
        );

        summary.add(
                totalPanel,
                BorderLayout.EAST
        );

        JPanel actions = new JPanel(
                new BorderLayout(12, 0)
        );

        actions.setOpaque(false);

        JButton cancelButton =
                CheckpointTheme.createButton(
                        "Cancel"
                );

        cancelButton.setBackground(
                CheckpointTheme.SURFACE_LIGHT
        );

        cancelButton.setForeground(
                CheckpointTheme.TEXT
        );

        cancelButton.addActionListener(
                e -> dispose()
        );

        addButton.setFont(
                new Font("Segoe UI", Font.BOLD, 16)
        );

        actions.add(
                cancelButton,
                BorderLayout.WEST
        );

        actions.add(
                addButton,
                BorderLayout.CENTER
        );

        footer.add(summary);

        footer.add(Box.createVerticalStrut(16));

        footer.add(actions);

        return footer;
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

    // Retrieve selected customizations

    private Map<String, List<CustomizationOption>>
    getSelectedCustomizations() {

        Map<String, List<CustomizationOption>>
                selections = new LinkedHashMap<>();

        for (Map.Entry<CustomizationGroup,
                List<AbstractButton>> entry
                : optionButtons.entrySet()) {

            List<CustomizationOption>
                    selectedOptions = new ArrayList<>();

            for (AbstractButton button
                    : entry.getValue()) {

                if (button.isSelected()) {

                    CustomizationOption option =
                            (CustomizationOption)
                                    button.getClientProperty(
                                            "option"
                                    );

                    selectedOptions.add(option);
                }
            }

            if (!selectedOptions.isEmpty()) {

                selections.put(
                        entry.getKey().getName(),
                        selectedOptions
                );
            }
        }

        return selections;
    }

    // Required customization validation

    private boolean hasRequiredSelections() {

        for (Map.Entry<CustomizationGroup,
                List<AbstractButton>> entry
                : optionButtons.entrySet()) {

            if (!entry.getKey().isRequired()) {
                continue;
            }

            boolean selected =
                    entry.getValue()
                            .stream()
                            .anyMatch(
                                    AbstractButton::isSelected
                            );

            if (!selected) {
                return false;
            }
        }

        return true;
    }

    // Live pricing and button state

    private void updatePrice() {

        OrderItem preview = new OrderItem(
                restaurant,
                menuItem,
                quantity,
                getSelectedCustomizations()
        );

        totalLabel.setText(
                formatPrice(preview.getSubtotal())
        );

        quantityLabel.setText(
                String.valueOf(quantity)
        );

        decreaseButton.setEnabled(
                !editing && quantity > 1
        );

        increaseButton.setEnabled(
                !editing && quantity < 99
        );

        if (editing) {

            addButton.setText("Save Changes");

        } else {

            addButton.setText(
                    "Add " + quantity + " to Loadout"
            );
        }

        addButton.setEnabled(
                hasRequiredSelections()
        );
    }

    // Currency formatting

    private String formatPrice(BigDecimal price) {

        return "$" + price.setScale(
                2,
                RoundingMode.HALF_UP
        ).toPlainString();
    }

    // Confirm the selection

    private void confirmSelection() {

        if (!hasRequiredSelections()) {
            return;
        }

        result = new OrderItem(
                restaurant,
                menuItem,
                quantity,
                getSelectedCustomizations()
        );

        dispose();
    }

    public OrderItem getResult() {

        return result;
    }

    private String getFoodArtworkPath() {
        String folder = switch (restaurant.getId()) {
            case "the_crafting_table" -> "crafting_table";
            case "night_city_noodles" -> "night_city_noodles";
            case "atomic_bites" -> "atomic_bites";
            case "poke_pantry" -> "poke_pantry";
            case "the_great_hall" -> "great_hall";
            default -> restaurant.getId();
        };
        return "/images/food/" + folder + "/" + menuItem.getId() + ".jpg";
    }
}
