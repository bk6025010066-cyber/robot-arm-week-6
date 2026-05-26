package armrobot.model;

import armrobot.interfaces.Displayable;

public class ObjectItem implements Displayable {
    private int itemId;
    private String name;
    private String shape;
    private double weight;
    private boolean picked;
    private static int itemCount = 0;

    public ObjectItem(int itemId, String name, String shape, double weight) {
        setItemId(itemId);
        this.name = cleanText(name, "Unknown Item");
        setShape(shape);
        setWeight(weight);
        this.picked = false;
        itemCount++;
    }

    private String cleanText(String value, String defaultValue) {
        if (value == null || value.trim().isEmpty()) {
            return defaultValue;
        }
        return value.trim();
    }

    private void setItemId(int itemId) {
        this.itemId = (itemId > 0) ? itemId : 0;
    }

    public int getItemId() {
        return itemId;
    }

    public String getName() {
        return name;
    }

    public String getShape() {
        return shape;
    }

    public double getWeight() {
        return weight;
    }

    public boolean isPicked() {
        return picked;
    }

    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name.trim();
        }
    }

    public void setShape(String shape) {
        if (shape == null || shape.trim().isEmpty()) {
            this.shape = "Unknown";
            return;
        }
        if (shape.equalsIgnoreCase("Cube") || shape.equalsIgnoreCase("Sphere")) {
            this.shape = shape.trim();
        } else {
            this.shape = "Unknown";
        }
    }

    public void setWeight(double weight) {
        this.weight = (weight >= 0) ? weight : 0;
    }

    public void markPicked() {
        this.picked = true;
    }

    public void markDropped() {
        this.picked = false;
    }

    @Override
    public void displayInfo() {
        System.out.println("Item ID: " + itemId + " | Name: " + name + 
                           " | Shape: " + shape + " | Weight: " + weight + 
                           " | Picked: " + picked);
    }

    public static int getItemCount() {
        return itemCount;
    }
}