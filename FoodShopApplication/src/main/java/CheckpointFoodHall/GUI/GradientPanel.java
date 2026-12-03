package CheckpointFoodHall.GUI;

import javax.swing.*;
import java.awt.*;

public class GradientPanel extends JPanel {

    private final Color startColor;
    private final Color middleColor;
    private final Color endColor;

    public GradientPanel(
            Color startColor,
            Color middleColor,
            Color endColor) {

        this.startColor = startColor;
        this.middleColor = middleColor;
        this.endColor = endColor;

        setOpaque(true);
    }

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        int width = getWidth();
        int height = getHeight();

        if (width <= 0 || height <= 0) {
            return;
        }

        Graphics2D graphics = (Graphics2D) g.create();

        graphics.setRenderingHint(
                RenderingHints.KEY_RENDERING,
                RenderingHints.VALUE_RENDER_QUALITY
        );

        LinearGradientPaint gradient =
                new LinearGradientPaint(
                        0f,
                        0f,
                        (float) width,
                        (float) height,
                        new float[]{0f, 0.5f, 1f},
                        new Color[]{
                                startColor,
                                middleColor,
                                endColor
                        }
                );

        graphics.setPaint(gradient);

        graphics.fillRect(0, 0, width, height);

        graphics.dispose();
    }
}
