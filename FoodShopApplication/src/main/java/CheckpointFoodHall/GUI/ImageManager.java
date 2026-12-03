package CheckpointFoodHall.GUI;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;

public final class ImageManager {

    private ImageManager() {
    }

    public static ImageIcon loadImage(
            String path, int width, int height) {

        return scaleImage(path, width, height, true);
    }

    public static ImageIcon loadFitImage(
            String path, int width, int height) {

        return scaleImage(path, width, height, false);
    }

    public static ImageIcon loadCoverImage(
            String path, int width, int height) {

        return scaleImage(path, width, height, true);
    }

    private static ImageIcon scaleImage(
            String path,
            int width,
            int height,
            boolean cover) {

        URL resource = ImageManager.class.getResource(path);

        if (resource == null || width <= 0 || height <= 0) {
            return null;
        }

        try {

            BufferedImage original = ImageIO.read(resource);

            if (original == null) {
                return null;
            }

            double widthScale =
                    (double) width / original.getWidth();

            double heightScale =
                    (double) height / original.getHeight();

            double scale = cover
                    ? Math.max(widthScale, heightScale)
                    : Math.min(widthScale, heightScale);

            int scaledWidth = Math.max(
                    1,
                    (int) Math.round(original.getWidth() * scale)
            );

            int scaledHeight = Math.max(
                    1,
                    (int) Math.round(original.getHeight() * scale)
            );

            BufferedImage result = new BufferedImage(
                    width,
                    height,
                    BufferedImage.TYPE_INT_ARGB
            );

            Graphics2D graphics = result.createGraphics();

            graphics.setRenderingHint(
                    RenderingHints.KEY_INTERPOLATION,
                    RenderingHints.VALUE_INTERPOLATION_BICUBIC
            );

            graphics.setRenderingHint(
                    RenderingHints.KEY_RENDERING,
                    RenderingHints.VALUE_RENDER_QUALITY
            );

            graphics.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            int x = (width - scaledWidth) / 2;
            int y = (height - scaledHeight) / 2;

            graphics.drawImage(
                    original,
                    x,
                    y,
                    scaledWidth,
                    scaledHeight,
                    null
            );

            graphics.dispose();

            return new ImageIcon(result);

        } catch (IOException exception) {

            System.err.println(
                    "Unable to load image: " + path
            );

            return null;
        }
    }
}