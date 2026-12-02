package CheckpointFoodHall.Models;

import java.util.List;

public class CustomizationGroup {

    private String name;
    private boolean required;
    private String selectionType;
    private int minSelections;
    private int maxSelections;
    private List<CustomizationOption> options;

    // No-argument constructor
    public CustomizationGroup() {
    }

    // Parameterized constructor
    public CustomizationGroup(String name, boolean required,
                              String selectionType, int minSelections,
                              int maxSelections,
                              List<CustomizationOption> options) {

        this.name = name;
        this.required = required;
        this.selectionType = selectionType;
        this.minSelections = minSelections;
        this.maxSelections = maxSelections;
        this.options = options;
    }

    // Getters
    public String getName() {
        return name;
    }

    public boolean isRequired() {
        return required;
    }

    public String getSelectionType() {
        return selectionType;
    }

    public int getMinSelections() {
        return minSelections;
    }

    public int getMaxSelections() {
        return maxSelections;
    }

    public List<CustomizationOption> getOptions() {
        return options;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setRequired(boolean required) {
        this.required = required;
    }

    public void setSelectionType(String selectionType) {
        this.selectionType = selectionType;
    }

    public void setMinSelections(int minSelections) {
        this.minSelections = minSelections;
    }

    public void setMaxSelections(int maxSelections) {
        this.maxSelections = maxSelections;
    }

    public void setOptions(List<CustomizationOption> options) {
        this.options = options;
    }
}
