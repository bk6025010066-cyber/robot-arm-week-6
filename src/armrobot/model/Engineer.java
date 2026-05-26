package armrobot.model;

public class Engineer extends User {

    public Engineer(int id, String name, String phone) {
        super(id, name, phone, "Engineer");
    }

    public void operateRobot() {
        System.out.println(getName() + " is operating the robot arm.");
    }
}