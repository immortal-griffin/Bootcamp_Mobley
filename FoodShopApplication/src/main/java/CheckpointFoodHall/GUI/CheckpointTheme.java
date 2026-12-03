package CheckpointFoodHall.GUI;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public final class CheckpointTheme {

    public static final Color BACKGROUND =
            new Color(16, 17, 19);

    public static final Color SURFACE =
            new Color(27, 29, 32);

    public static final Color SURFACE_LIGHT =
            new Color(38, 40, 44);

    public static final Color GOLD =
            new Color(212, 175, 55);

    public static final Color TEXT =
            new Color(240, 240, 240);

    public static final Color MUTED_TEXT =
            new Color(155, 155, 155);

    public static final Color SUCCESS =
            new Color(130, 173, 100);

    public static final Font TITLE_FONT =
            new Font("Segoe UI", Font.BOLD, 32);

    public static final Font HEADING_FONT =
            new Font("Segoe UI", Font.BOLD, 22);

    public static final Font BODY_FONT =
            new Font("Segoe UI", Font.PLAIN, 15);

    private CheckpointTheme() {
    }

    public static JButton createButton(String text) {

        JButton button = new JButton(text);

        button.setFont(BODY_FONT);
        button.setBackground(GOLD);
        button.setForeground(BACKGROUND);
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(12, 20, 12, 20));
        button.setCursor(
                Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );

        return button;
    }

    public static JLabel createLabel(String text, Font font) {

        JLabel label = new JLabel(text);

        label.setFont(font);
        label.setForeground(TEXT);

        return label;
    }
}