package CheckpointFoodHall.Menu;

    import CheckpointFoodHall.Models.CustomizationGroup;

    import java.math.BigDecimal;
    import java.util.List;

public class MenuItem {

    private String id;
    private String name;
    private String description;
    private String itemType;
    private String menuCategory;
    private BigDecimal basePrice;
    private boolean available;
    private List<CustomizationGroup> customizations;

    // No-argument constructor
    public MenuItem() {
    }

    // Parameterized constructor
    public MenuItem(String id, String name, String description,
                    String itemType, String menuCategory,
                    BigDecimal basePrice, boolean available,
                    List<CustomizationGroup> customizations) {

        this.id = id;
        this.name = name;
        this.description = description;
        this.itemType = itemType;
        this.menuCategory = menuCategory;
        this.basePrice = basePrice;
        this.available = available;
        this.customizations = customizations;
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public String getItemType() {
        return itemType;
    }

    public String getMenuCategory() {
        return menuCategory;
    }

    public BigDecimal getBasePrice() {
        return basePrice;
    }

    public boolean isAvailable() {
        return available;
    }

    public List<CustomizationGroup> getCustomizations() {
        return customizations;
    }

    // Setters
    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setItemType(String itemType) {
        this.itemType = itemType;
    }

    public void setMenuCategory(String menuCategory) {
        this.menuCategory = menuCategory;
    }

    public void setBasePrice(BigDecimal basePrice) {
        this.basePrice = basePrice;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public void setCustomizations(List<CustomizationGroup> customizations) {
        this.customizations = customizations;
    }
}

