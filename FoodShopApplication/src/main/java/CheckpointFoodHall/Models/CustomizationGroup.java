package CheckpointFoodHall.Models;

import java.util.List;

public class CustomizationGroup {

    private String id;
    private String name;
    private boolean required;
    private String selectionMode;
    private List<CustomizationOption> choices;

    public CustomizationGroup() {
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public boolean isRequired() {
        return required;
    }

    public String getSelectionMode() {
        return selectionMode;
    }

    public List<CustomizationOption> getChoices() {
        return choices;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setRequired(boolean required) {
        this.required = required;
    }

    public void setSelectionMode(String selectionMode) {
        this.selectionMode = selectionMode;
    }

    public void setChoices(List<CustomizationOption> choices) {
        this.choices = choices;
    }
}