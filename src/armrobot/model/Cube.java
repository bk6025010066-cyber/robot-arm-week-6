package armrobot.model;

public class Cube extends ObjectItem {

    public Cube(int itemId, String name, double weight) {
        super(itemId, name, "Cube", weight);
    }

    public void stack() {
        System.out.println(getName() + " can be stacked on other cubes.");
    }
}