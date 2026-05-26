package armrobot.model;

public class User extends Person {
    private String role;
    private static int userCount = 0;

    public User(int id, String name, String phone, String role) {
        super(id, name, phone);
        setRole(role);
        userCount++;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        if (role == null || role.trim().isEmpty()) {
            this.role = "Operator";
        } else {
            this.role = role.trim();
        }
    }

    @Override
    public void displayInfo() {
        System.out.println("User ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Phone: " + phone);
        System.out.println("Role: " + role);
    }

    public static int getUserCount() {
        return userCount;
    }
}