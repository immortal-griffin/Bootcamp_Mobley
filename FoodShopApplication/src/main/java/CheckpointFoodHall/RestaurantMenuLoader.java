package CheckpointFoodHall;

import CheckpointFoodHall.Models.RestaurantMenu;
import com.google.gson.Gson;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;

public class RestaurantMenuLoader {

    public static RestaurantMenu loadMenu(String fileName) {

        Gson gson = new Gson();

        InputStream input = RestaurantMenuLoader.class
                .getClassLoader()
                .getResourceAsStream(fileName);

        if (input == null) {
            throw new RuntimeException(
                    "Could not find menu file: " + fileName
            );
        }

        try (Reader reader = new InputStreamReader(
                input, StandardCharsets.UTF_8)) {

            RestaurantMenu menu =
                    gson.fromJson(reader, RestaurantMenu.class);

            if (menu == null
                    || menu.getRestaurant() == null
                    || menu.getMenuItems() == null) {

                throw new IllegalStateException(
                        "Invalid menu structure: " + fileName
                );
            }

            return menu;

        } catch (Exception e) {
            throw new RuntimeException(
                    "Failed to load menu: " + fileName, e
            );
        }
    }
}
