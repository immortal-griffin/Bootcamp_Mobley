package CheckpointFoodHall.GUI;

import java.awt.Color;

public class RestaurantTheme {

    private final Color accentColor;
    private final Color secondaryAccentColor;

    private final Color gradientStart;
    private final Color gradientMiddle;
    private final Color gradientEnd;

    private final String tagline;
    private final String description;

    private final String bannerPath;
    private final String foodArtworkDirectory;

    public RestaurantTheme(
            Color accentColor,
            Color secondaryAccentColor,
            Color gradientStart,
            Color gradientMiddle,
            Color gradientEnd,
            String tagline,
            String description,
            String bannerPath,
            String foodArtworkDirectory) {

        this.accentColor = accentColor;
        this.secondaryAccentColor = secondaryAccentColor;

        this.gradientStart = gradientStart;
        this.gradientMiddle = gradientMiddle;
        this.gradientEnd = gradientEnd;

        this.tagline = tagline;
        this.description = description;

        this.bannerPath = bannerPath;
        this.foodArtworkDirectory = foodArtworkDirectory;
    }

    public Color getAccentColor() {
        return accentColor;
    }

    public Color getSecondaryAccentColor() {
        return secondaryAccentColor;
    }

    public Color getGradientStart() {
        return gradientStart;
    }

    public Color getGradientMiddle() {
        return gradientMiddle;
    }

    public Color getGradientEnd() {
        return gradientEnd;
    }

    public String getTagline() {
        return tagline;
    }

    public String getDescription() {
        return description;
    }

    public String getBannerPath() {
        return bannerPath;
    }

    public String getFoodArtworkDirectory() {
        return foodArtworkDirectory;
    }

    public String getFoodArtworkPath(String itemId) {

        return foodArtworkDirectory
                + "/"
                + itemId
                + ".jpg";
    }
}
