package CheckpointFoodHall.Models;

import java.math.BigDecimal;

public class CustomizationOption {

    private String name;
    private String description;
    private BigDecimal additionalPrice;

    // No-argument constructor
    public CustomizationOption() {
    }

    // Parameterized constructor
    public CustomizationOption(String name, String description,
                               BigDecimal additionalPrice) {

        this.name = name;
        this.description = description;
        this.additionalPrice = additionalPrice;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public BigDecimal getAdditionalPrice() {
        return additionalPrice;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setAdditionalPrice(BigDecimal additionalPrice) {
        this.additionalPrice = additionalPrice;
    }
}
