
package CheckpointFoodHall.GUI;

import CheckpointFoodHall.Models.Order;
import CheckpointFoodHall.Models.OrderItem;
import CheckpointFoodHall.Models.CustomizationOption;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Map;

public class CheckoutDialog extends JDialog {

    private static final Color EMERALD =
            new Color(130, 173, 100);

    private final Order order;

    private boolean confirmed = false;

    public CheckoutDialog(
            JFrame parent,
            Order order) {

        super(parent, "Confirm Your Order", true);

        this.order = order;

        setSize(680, 740);

        setMinimumSize(new Dimension(500, 500));

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel root = new JPanel(
                new BorderLayout()
        );

        root.setBackground(
                CheckpointTheme.BACKGROUND
        );

        setContentPane(root);

        root.add(
                createHeader(),
                BorderLayout.NORTH
        );

        root.add(
                createOrderReview(),
                BorderLayout.CENTER
        );

        root.add(
                createFooter(),
                BorderLayout.SOUTH
        );

        setLocationRelativeTo(parent);
    }

    // Branded header

    private JPanel createHeader() {

        JPanel header = new JPanel();

        header.setLayout(
                new BoxLayout(
                        header,
                        BoxLayout.Y_AXIS
                )
        );

        header.setBackground(
                CheckpointTheme.SURFACE
        );

        header.setBorder(
                new EmptyBorder(20, 25, 20, 25)
        );

        JLabel brand = CheckpointTheme.createLabel(
                "CHECKPOINT FOOD HALL",
                new Font("Segoe UI", Font.BOLD, 14)
        );

        brand.setForeground(
                CheckpointTheme.GOLD
        );

        brand.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        JLabel title = CheckpointTheme.createLabel(
                "Ready for your adventure?",
                new Font("Segoe UI", Font.BOLD, 28)
        );

        title.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        JLabel subtitle =
                CheckpointTheme.createLabel(
                        "Review your Loadout before "
                                + "completing your order.",
                        CheckpointTheme.BODY_FONT
                );

        subtitle.setForeground(
                CheckpointTheme.MUTED_TEXT
        );

        subtitle.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        header.add(brand);

        header.add(Box.createVerticalStrut(12));

        header.add(title);

        header.add(Box.createVerticalStrut(8));

        header.add(subtitle);

        return header;
    }

    // Scrollable order review

    private JScrollPane createOrderReview() {

        GradientPanel content =
                new GradientPanel(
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
                new EmptyBorder(24, 24, 24, 24)
        );

        JLabel restaurant =
                CheckpointTheme.createLabel(
                        "THE CRAFTING TABLE",
                        CheckpointTheme.HEADING_FONT
                );

        restaurant.setForeground(EMERALD);

        restaurant.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        content.add(restaurant);

        content.add(
                Box.createVerticalStrut(8)
        );

        JLabel quantity =
                CheckpointTheme.createLabel(
                        order.getTotalQuantity()
                                + " item(s) in your Loadout",
                        CheckpointTheme.BODY_FONT
                );

        quantity.setForeground(
                CheckpointTheme.MUTED_TEXT
        );

        quantity.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        content.add(quantity);

        content.add(
                Box.createVerticalStrut(20)
        );

        for (OrderItem item : order.getItems()) {

            content.add(
                    createOrderItemCard(item)
            );

            content.add(
                    Box.createVerticalStrut(12)
            );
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

        return scrollPane;
    }

    // Individual order review card

    private JPanel createOrderItemCard(
            OrderItem item) {

        JPanel card = new JPanel(
                new BorderLayout(15, 0)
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
                        new EmptyBorder(16, 16, 16, 16)
                )
        );

        ResponsiveImagePanel artwork =
                new ResponsiveImagePanel(
                        "/images/food/crafting_table/"
                                + item.getMenuItem().getId()
                                + ".jpg"
                );

        artwork.setPreferredSize(
                new Dimension(100, 75)
        );

        if (artwork.hasImage()) {

            JPanel imageWrapper = new JPanel(
                    new GridBagLayout()
            );

            imageWrapper.setOpaque(false);

            imageWrapper.add(artwork);

            card.add(
                    imageWrapper,
                    BorderLayout.WEST
            );
        }

        JPanel details = new JPanel();

        details.setLayout(
                new BoxLayout(
                        details,
                        BoxLayout.Y_AXIS
                )
        );

        details.setOpaque(false);

        JLabel name = CheckpointTheme.createLabel(
                item.getQuantity()
                        + " x "
                        + item.getMenuItem().getName(),
                new Font("Segoe UI", Font.BOLD, 17)
        );

        name.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        details.add(name);

        details.add(
                Box.createVerticalStrut(6)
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

        details.add(unitPrice);

        Map<String, List<CustomizationOption>>
                selections =
                item.getSelectedCustomizations();

        if (selections != null
                && !selections.isEmpty()) {

            details.add(
                    Box.createVerticalStrut(8)
            );

            for (Map.Entry<String,
                    List<CustomizationOption>> entry
                    : selections.entrySet()) {

                JLabel group =
                        CheckpointTheme.createLabel(
                                entry.getKey(),
                                new Font(
                                        "Segoe UI",
                                        Font.BOLD,
                                        12
                                )
                        );

                group.setForeground(EMERALD);

                group.setAlignmentX(
                        Component.LEFT_ALIGNMENT
                );

                details.add(group);

                for (CustomizationOption option
                        : entry.getValue()) {

                    JLabel optionLabel =
                            CheckpointTheme.createLabel(
                                    "  \u2022 "
                                            + option.getName(),
                                    new Font(
                                            "Segoe UI",
                                            Font.PLAIN,
                                            13
                                    )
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
                        Box.createVerticalStrut(5)
                );
            }
        }

        JLabel subtotal =
                CheckpointTheme.createLabel(
                        formatPrice(item.getSubtotal()),
                        new Font(
                                "Segoe UI",
                                Font.BOLD,
                                20
                        )
                );

        subtotal.setForeground(
                CheckpointTheme.GOLD
        );

        subtotal.setVerticalAlignment(
                SwingConstants.TOP
        );

        card.add(
                details,
                BorderLayout.CENTER
        );

        card.add(
                subtotal,
                BorderLayout.EAST
        );

        card.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        card.getPreferredSize().height
                )
        );

        return card;
    }

    // Fixed checkout footer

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
                                CheckpointTheme.GOLD
                        ),
                        new EmptyBorder(20, 24, 20, 24)
                )
        );

        JPanel summary = new JPanel(
                new BorderLayout()
        );

        summary.setOpaque(false);

        JLabel totalTitle =
                CheckpointTheme.createLabel(
                        "Order Total",
                        CheckpointTheme.HEADING_FONT
                );

        JLabel total =
                CheckpointTheme.createLabel(
                        formatPrice(order.getTotal()),
                        new Font(
                                "Segoe UI",
                                Font.BOLD,
                                30
                        )
                );

        total.setForeground(
                CheckpointTheme.GOLD
        );

        summary.add(
                totalTitle,
                BorderLayout.WEST
        );

        summary.add(
                total,
                BorderLayout.EAST
        );

        JPanel actions = new JPanel(
                new GridLayout(1, 2, 12, 0)
        );

        actions.setOpaque(false);

        JButton cancelButton =
                CheckpointTheme.createButton(
                        "Return to Loadout"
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

        JButton confirmButton =
                CheckpointTheme.createButton(
                        "Confirm Order"
                );

        confirmButton.setFont(
                new Font("Segoe UI", Font.BOLD, 16)
        );

        confirmButton.setEnabled(
                !order.isEmpty()
        );

        confirmButton.addActionListener(e -> {

            if (!order.isEmpty()) {

                confirmed = true;

                dispose();
            }
        });

        actions.add(cancelButton);

        actions.add(confirmButton);

        footer.add(summary);

        footer.add(
                Box.createVerticalStrut(18)
        );

        footer.add(actions);

        return footer;
    }

    private String formatPrice(
            BigDecimal price) {

        return "$"
                + price.setScale(
                2,
                RoundingMode.HALF_UP
        ).toPlainString();
    }

    public boolean isConfirmed() {

        return confirmed;
    }
}
