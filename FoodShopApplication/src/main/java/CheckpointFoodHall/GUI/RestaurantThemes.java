package CheckpointFoodHall.GUI;

import java.awt.Color;
import java.util.Map;

public final class RestaurantThemes {

    public static final RestaurantTheme CRAFTING_TABLE =
            new RestaurantTheme(
                    new Color(130, 173, 100),
                    CheckpointTheme.GOLD,
                    new Color(32, 61, 43),
                    CheckpointTheme.BACKGROUND,
                    new Color(57, 43, 26),

                    "An Adventurer's Eatery",

                    "Rest, refuel, and prepare for your next "
                            + "adventure with Minecraft-inspired cuisine.",

                    "/images/restaurants/crafting_table.jpg",
                    "/images/food/crafting_table"
            );

    public static final RestaurantTheme NIGHT_CITY_NOODLES =
            new RestaurantTheme(
                    new Color(242, 59, 184),
                    new Color(0, 217, 245),
                    new Color(41, 20, 61),
                    new Color(12, 13, 22),
                    new Color(18, 48, 61),

                    "Street Food for a Higher World",

                    "Experience bold street food, neon-lit flavors, "
                            + "and futuristic cuisine inspired by Night City.",

                    "/images/restaurants/night_city_noodles.jpg",
                    "/images/food/night_city_noodles"
            );

    public static final RestaurantTheme ATOMIC_BITES =
            new RestaurantTheme(
                    new Color(229, 182, 92),
                    new Color(101, 184, 166),
                    new Color(73, 53, 30),
                    new Color(23, 27, 24),
                    new Color(25, 58, 54),

                    "Classic Comfort Food for a Wasteland World",

                    "Take shelter from the wasteland and enjoy "
                            + "classic retro-American comfort food.",

                    "/images/restaurants/atomic_bites.jpg",
                    "/images/food/atomic_bites"
            );

    public static final RestaurantTheme POKE_PANTRY =
            new RestaurantTheme(
                    new Color(255, 135, 156),
                    new Color(141, 205, 244),
                    new Color(68, 38, 59),
                    new Color(32, 33, 43),
                    new Color(37, 59, 80),

                    "Delicious Discoveries Await",

                    "Discover colorful treats, comforting meals, "
                            + "and flavors inspired by the Pokemon world.",

                    "/images/restaurants/poke_pantry.jpg",
                    "/images/food/poke_pantry"
            );

    public static final RestaurantTheme GREAT_HALL =
            new RestaurantTheme(
                    new Color(226, 161, 106),
                    new Color(121, 185, 232),
                    new Color(64, 48, 35),
                    new Color(23, 29, 36),
                    new Color(32, 59, 80),

                    "Keeping Your Colony Well Fed",

                    "Recharge your calories with hearty colony "
                            + "cuisine inspired by Oxygen Not Included.",

                    "/images/restaurants/great_hall.jpg",
                    "/images/food/great_hall"
            );

    private static final Map<String, RestaurantTheme> THEMES =
            Map.of(
                    "the_crafting_table", CRAFTING_TABLE,
                    "night_city_noodles", NIGHT_CITY_NOODLES,
                    "atomic_bites", ATOMIC_BITES,
                    "poke_pantry", POKE_PANTRY,
                    "the_great_hall", GREAT_HALL
            );

    private RestaurantThemes() {
        // Prevent creation of registry instances.
    }

    public static RestaurantTheme getTheme(
            String restaurantId) {

        RestaurantTheme theme = restaurantId == null
                ? null
                : THEMES.get(restaurantId);

        if (theme == null) {

            throw new IllegalArgumentException(
                    "Unknown restaurant theme: "
                            + restaurantId
            );
        }

        return theme;
    }
}