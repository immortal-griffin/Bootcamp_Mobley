package CheckpointFoodHall.Models;

import java.math.BigDecimal;

public class CustomizationOption {

    private String id;
    private String name;
    private BigDecimal priceAdjustment;

    public CustomizationOption() {
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getPriceAdjustment() {
        return priceAdjustment;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPriceAdjustment(BigDecimal priceAdjustment) {
        this.priceAdjustment = priceAdjustment;
    }
}