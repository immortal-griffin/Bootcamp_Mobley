package CheckpointFoodHall;

public class RestaurantInfo {

    private String id;
    private String name;
    private String currency;

    // No-argument constructor
    public RestaurantInfo() {
    }

    // Parameterized constructor
    public RestaurantInfo(String id, String name, String currency) {
        this.id = id;
        this.name = name;
        this.currency = currency;
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCurrency() {
        return currency;
    }

    // Setters
    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }
}
