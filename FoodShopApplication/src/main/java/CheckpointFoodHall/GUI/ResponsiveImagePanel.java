package CheckpointFoodHall.GUI;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;

public class ResponsiveImagePanel extends JPanel {

    private BufferedImage image;

    public ResponsiveImagePanel(String imagePath) {

        setBackground(CheckpointTheme.SURFACE);

        loadImage(imagePath);
    }

    private void loadImage(String imagePath) {

        URL resource = getClass().getResource(imagePath);

        if (resource == null) {
            return;
        }

        try {

            image = ImageIO.read(resource);

        } catch (IOException exception) {

            System.err.println(
                    "Unable to load image: " + imagePath
            );
        }
    }

    public boolean hasImage() {

        return image != null;
    }

    @Override
    protected void paintComponent(Graphics graphics) {

        super.paintComponent(graphics);

        if (image == null) {
            return;
        }

        Graphics2D graphics2D =
                (Graphics2D) graphics.create();

        graphics2D.setRenderingHint(
                RenderingHints.KEY_INTERPOLATION,
                RenderingHints.VALUE_INTERPOLATION_BICUBIC
        );

        graphics2D.setRenderingHint(
                RenderingHints.KEY_RENDERING,
                RenderingHints.VALUE_RENDER_QUALITY
        );

        int panelWidth = getWidth();
        int panelHeight = getHeight();

        double widthScale =
                (double) panelWidth / image.getWidth();

        double heightScale =
                (double) panelHeight / image.getHeight();

        double scale = Math.min(
                widthScale,
                heightScale
        );

        int imageWidth = (int) Math.round(
                image.getWidth() * scale
        );

        int imageHeight = (int) Math.round(
                image.getHeight() * scale
        );

        int x = (panelWidth - imageWidth) / 2;
        int y = (panelHeight - imageHeight) / 2;

        graphics2D.drawImage(
                image,
                x,
                y,
                imageWidth,
                imageHeight,
                null
        );

        graphics2D.dispose();
    }
}
