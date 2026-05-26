package armrobot.model;

import armrobot.interfaces.Displayable;
import armrobot.interfaces.RobotSearchable;
import armrobot.interfaces.ItemSearchable;
import java.util.ArrayList;

public class ArmRobotSystem implements Displayable, RobotSearchable, ItemSearchable {
    private String systemName;
    private ArrayList<User> users;
    private ArrayList<RobotArm> robots;
    private ArrayList<ObjectItem> items;
    private ArrayList<RobotTask> tasks;

    public ArmRobotSystem(String systemName) {
        if (systemName == null || systemName.trim().isEmpty()) {
            this.systemName = "Arm Robot Control System";
        } else {
            this.systemName = systemName.trim();
        }
        this.users = new ArrayList<>();
        this.robots = new ArrayList<>();
        this.items = new ArrayList<>();
        this.tasks = new ArrayList<>();
    }

    // Add methods
    public boolean addUser(User user) {
        if (user == null) return false;
        users.add(user);
        return true;
    }

    public boolean addRobot(RobotArm robot) {
        if (robot == null) return false;
        robots.add(robot);
        return true;
    }

    public boolean addItem(ObjectItem item) {
        if (item == null) return false;
        items.add(item);
        return true;
    }

    // Search methods
    public User searchUserById(int userId) {
        for (User user : users) {
            if (user.getId() == userId) {
                return user;
            }
        }
        return null;
    }

    @Override
    public RobotArm searchRobotById(int robotId) {
        for (RobotArm robot : robots) {
            if (robot.getRobotId() == robotId) {
                return robot;
            }
        }
        return null;
    }

    @Override
    public ObjectItem searchItemById(int itemId) {
        for (ObjectItem item : items) {
            if (item.getItemId() == itemId) {
                return item;
            }
        }
        return null;
    }

    // Assign user to robot
    public boolean assignUserToRobot(int userId, int robotId) {
        User user = searchUserById(userId);
        RobotArm robot = searchRobotById(robotId);
        
        if (user == null) {
            System.out.println("Cannot assign user. User ID " + userId + " not found.");
            return false;
        }
        if (robot == null) {
            System.out.println("Cannot assign robot. Robot ID " + robotId + " not found.");
            return false;
        }
        
        robot.assignController(user);
        return true;
    }

    // Create task
    public RobotTask createTask(int taskId, int robotId, int itemId, String taskName) {
        RobotArm robot = searchRobotById(robotId);
        ObjectItem item = searchItemById(itemId);
        
        if (robot == null) {
            System.out.println("Cannot create task. Robot ID " + robotId + " not found.");
            return null;
        }
        if (item == null) {
            System.out.println("Cannot create task. Item ID " + itemId + " not found.");
            return null;
        }
        
        RobotTask task = new RobotTask(taskId, robot, item, taskName);
        tasks.add(task);
        return task;
    }

    // Display methods
    public void displayAllRobots() {
        System.out.println("\n========== Robot List ==========");
        if (robots.isEmpty()) {
            System.out.println("No robots available.");
            return;
        }
        for (RobotArm robot : robots) {
            robot.displayInfo();
        }
        System.out.println("===============================");
    }

    public void displayAllItems() {
        System.out.println("\n========== Item List ==========");
        if (items.isEmpty()) {
            System.out.println("No items available.");
            return;
        }
        for (ObjectItem item : items) {
            item.displayInfo();
        }
        System.out.println("==============================");
    }

    public void displayAllTasks() {
        System.out.println("\n========== Task List ==========");
        if (tasks.isEmpty()) {
            System.out.println("No tasks created yet.");
            return;
        }
        for (RobotTask task : tasks) {
            task.displayInfo();
        }
        System.out.println("==============================");
    }

    // Getter methods for comparison with static counters
    public int getUserListSize() { return users.size(); }
    public int getRobotListSize() { return robots.size(); }
    public int getItemListSize() { return items.size(); }
    public int getTaskListSize() { return tasks.size(); }

    @Override
    public void displayInfo() {
        System.out.println("\n========== Arm Robot System Summary ==========");
        System.out.println("System Name: " + systemName);
        System.out.println("Users: " + users.size());
        System.out.println("Robots: " + robots.size());
        System.out.println("Items: " + items.size());
        System.out.println("Tasks: " + tasks.size());
        System.out.println("==============================================");
    }
}