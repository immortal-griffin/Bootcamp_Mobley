package CheckpointFoodHall;

import CheckpointFoodHall.Models.CraftingTableMenu;
import com.google.gson.Gson;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;

public class CraftingTableLoader {

    public static CraftingTableMenu loadMenu() {

        Gson gson = new Gson();

        InputStream input = CraftingTableLoader.class
                .getClassLoader()
                .getResourceAsStream("crafting_table_menu.json");

        if (input == null) {
            throw new RuntimeException(
                    "Could not find crafting_table_menu.json"
            );
        }

        try (Reader reader = new InputStreamReader(
                input, StandardCharsets.UTF_8)) {

            return gson.fromJson(reader, CraftingTableMenu.class);

        } catch (Exception e) {

            throw new RuntimeException(
                    "Failed to load Crafting Table menu.", e
            );
        }
    }
}
