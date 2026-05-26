package armrobot.model;

public class Sphere extends ObjectItem {

    public Sphere(int itemId, String name, double weight) {
        super(itemId, name, "Sphere", weight);
    }

    public void roll() {
        System.out.println(getName() + " can roll across the surface.");
    }
}