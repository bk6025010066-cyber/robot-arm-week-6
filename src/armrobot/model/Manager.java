package armrobot.model;

public class Manager extends User {

    public Manager(int id, String name, String phone) {
        super(id, name, phone, "Manager");
    }

    public void supervise() {
        System.out.println(getName() + " is supervising the robot operation.");
    }
}