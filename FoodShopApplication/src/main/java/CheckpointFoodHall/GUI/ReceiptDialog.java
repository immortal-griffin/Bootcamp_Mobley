
package CheckpointFoodHall.GUI;

import CheckpointFoodHall.Models.Receipt;
import CheckpointFoodHall.Services.ReceiptPrinter;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.file.Path;

public class ReceiptDialog extends JDialog {

    private static final Color EMERALD =
            new Color(130, 173, 100);

    private static final Color ERROR_COLOR =
            new Color(217, 130, 130);

    private final Receipt receipt;

    private final Path savedPath;

    private final ReceiptPrinter receiptPrinter =
            new ReceiptPrinter();

    public ReceiptDialog(
            JFrame parent,
            Receipt receipt,
            Path savedPath) {

        super(parent, "Adventure Unlocked!", true);

        this.receipt = receipt;

        this.savedPath = savedPath;

        setSize(700, 850);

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
                createCompletionHeader(),
                BorderLayout.NORTH
        );

        root.add(
                createReceiptContent(),
                BorderLayout.CENTER
        );

        root.add(
                createFooter(),
                BorderLayout.SOUTH
        );

        setLocationRelativeTo(parent);
    }

    // Transaction completion header

    private JPanel createCompletionHeader() {

        GradientPanel header =
                new GradientPanel(
                        new Color(32, 61, 43),
                        CheckpointTheme.BACKGROUND,
                        new Color(57, 43, 26)
                );

        header.setLayout(
                new BoxLayout(
                        header,
                        BoxLayout.Y_AXIS
                )
        );

        header.setBorder(
                new EmptyBorder(18, 24, 20, 24)
        );

        ImageIcon logo =
                ImageManager.loadFitImage(
                        "/images/branding/checkpoint_logo.png",
                        280,
                        150
                );

        if (logo != null) {

            JLabel logoLabel =
                    new JLabel(logo);

            logoLabel.setAlignmentX(
                    Component.CENTER_ALIGNMENT
            );

            header.add(logoLabel);

            header.add(
                    Box.createVerticalStrut(12)
            );
        }

        JLabel title = CheckpointTheme.createLabel(
                "Adventure Unlocked!",
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        34
                )
        );

        title.setForeground(
                CheckpointTheme.GOLD
        );

        title.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        JLabel success =
                CheckpointTheme.createLabel(
                        "\u2713 Order successfully completed",
                        new Font(
                                "Segoe UI",
                                Font.BOLD,
                                16
                        )
                );

        success.setForeground(EMERALD);

        success.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        JLabel tagline =
                CheckpointTheme.createLabel(
                        "Your next adventure awaits.",
                        CheckpointTheme.BODY_FONT
                );

        tagline.setForeground(
                CheckpointTheme.MUTED_TEXT
        );

        tagline.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        header.add(title);

        header.add(
                Box.createVerticalStrut(10)
        );

        header.add(success);

        header.add(
                Box.createVerticalStrut(6)
        );

        header.add(tagline);

        return header;
    }

    // Receipt summary and full itemized receipt

    private JPanel createReceiptContent() {

        JPanel content = new JPanel(
                new BorderLayout(0, 15)
        );

        content.setBackground(
                CheckpointTheme.BACKGROUND
        );

        content.setBorder(
                new EmptyBorder(18, 24, 18, 24)
        );

        content.add(
                createTransactionSummary(),
                BorderLayout.NORTH
        );

        JTextArea receiptArea =
                new JTextArea(
                        receiptPrinter.formatReceipt(
                                receipt
                        )
                );

        receiptArea.setEditable(false);

        receiptArea.setFont(
                new Font(
                        Font.MONOSPACED,
                        Font.PLAIN,
                        13
                )
        );

        receiptArea.setBackground(
                CheckpointTheme.SURFACE
        );

        receiptArea.setForeground(
                CheckpointTheme.TEXT
        );

        receiptArea.setCaretColor(
                CheckpointTheme.GOLD
        );

        receiptArea.setBorder(
                new EmptyBorder(18, 18, 18, 18)
        );

        receiptArea.setLineWrap(false);

        receiptArea.setCaretPosition(0);

        JScrollPane scrollPane =
                new JScrollPane(receiptArea);

        scrollPane.setBorder(
                BorderFactory.createLineBorder(
                        CheckpointTheme.SURFACE_LIGHT
                )
        );

        scrollPane.getVerticalScrollBar()
                .setUnitIncrement(18);

        content.add(
                scrollPane,
                BorderLayout.CENTER
        );

        return content;
    }

    // Transaction summary card

    private JPanel createTransactionSummary() {

        JPanel summary = new JPanel();

        summary.setLayout(
                new BoxLayout(
                        summary,
                        BoxLayout.Y_AXIS
                )
        );

        summary.setBackground(
                CheckpointTheme.SURFACE
        );

        summary.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                CheckpointTheme.SURFACE_LIGHT
                        ),
                        new EmptyBorder(18, 20, 18, 20)
                )
        );

        JLabel restaurant =
                CheckpointTheme.createLabel(
                        receipt.getRestaurantName(),
                        CheckpointTheme.HEADING_FONT
                );

        restaurant.setForeground(EMERALD);

        restaurant.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        summary.add(restaurant);

        summary.add(
                Box.createVerticalStrut(15)
        );

        summary.add(
                createSummaryRow(
                        "Transaction ID",
                        receipt.getReceiptId()
                )
        );

        summary.add(
                Box.createVerticalStrut(8)
        );

        int quantity = receipt.getItems()
                .stream()
                .mapToInt(item -> item.getQuantity())
                .sum();

        summary.add(
                createSummaryRow(
                        "Items ordered",
                        String.valueOf(quantity)
                )
        );

        summary.add(
                Box.createVerticalStrut(15)
        );

        JSeparator separator = new JSeparator();

        separator.setForeground(
                CheckpointTheme.SURFACE_LIGHT
        );

        summary.add(separator);

        summary.add(
                Box.createVerticalStrut(12)
        );

        JPanel totalRow = new JPanel(
                new BorderLayout()
        );

        totalRow.setOpaque(false);

        totalRow.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        JLabel totalTitle =
                CheckpointTheme.createLabel(
                        "Order Total",
                        CheckpointTheme.HEADING_FONT
                );

        JLabel total =
                CheckpointTheme.createLabel(
                        formatPrice(receipt.getTotal()),
                        new Font(
                                "Segoe UI",
                                Font.BOLD,
                                28
                        )
                );

        total.setForeground(
                CheckpointTheme.GOLD
        );

        totalRow.add(
                totalTitle,
                BorderLayout.WEST
        );

        totalRow.add(
                total,
                BorderLayout.EAST
        );

        summary.add(totalRow);

        return summary;
    }

    private JPanel createSummaryRow(
            String label,
            String value) {

        JPanel row = new JPanel(
                new BorderLayout()
        );

        row.setOpaque(false);

        row.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        JLabel labelComponent =
                CheckpointTheme.createLabel(
                        label,
                        CheckpointTheme.BODY_FONT
                );

        labelComponent.setForeground(
                CheckpointTheme.MUTED_TEXT
        );

        JLabel valueComponent =
                CheckpointTheme.createLabel(
                        value,
                        CheckpointTheme.BODY_FONT
                );

        row.add(
                labelComponent,
                BorderLayout.WEST
        );

        row.add(
                valueComponent,
                BorderLayout.EAST
        );

        return row;
    }

    // Receipt persistence status and navigation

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
                        new EmptyBorder(16, 24, 20, 24)
                )
        );

        JLabel status;

        if (savedPath != null) {

            status = CheckpointTheme.createLabel(
                    "\u2713 Receipt saved successfully",
                    CheckpointTheme.BODY_FONT
            );

            status.setForeground(EMERALD);

            status.setToolTipText(
                    savedPath.toAbsolutePath()
                            .toString()
            );

        } else {

            status = CheckpointTheme.createLabel(
                    "Order completed, but receipt "
                            + "could not be saved.",
                    CheckpointTheme.BODY_FONT
            );

            status.setForeground(ERROR_COLOR);
        }

        status.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        JButton returnButton =
                CheckpointTheme.createButton(
                        "Return to Checkpoint"
                );

        returnButton.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        17
                )
        );

        returnButton.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        returnButton.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        52
                )
        );

        returnButton.addActionListener(
                e -> dispose()
        );

        footer.add(status);

        footer.add(
                Box.createVerticalStrut(15)
        );

        footer.add(returnButton);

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
}
