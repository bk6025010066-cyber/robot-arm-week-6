package armrobot.model;

import armrobot.interfaces.Controllable;
import armrobot.interfaces.Displayable;

public class RobotArm implements Displayable, Controllable {
    private int robotId;
    private String robotName;
    private int posX;
    private int posY;
    private User controller;
    private ObjectItem heldItem;
    private String status;
    private static int robotCount = 0;

    public RobotArm(int robotId, String robotName) {
        setRobotId(robotId);
        this.robotName = cleanText(robotName, "Unnamed Robot");
        this.posX = 0;
        this.posY = 0;
        this.controller = null;
        this.heldItem = null;
        this.status = "Idle";
        robotCount++;
    }

    private String cleanText(String value, String defaultValue) {
        if (value == null || value.trim().isEmpty()) {
            return defaultValue;
        }
        return value.trim();
    }

    private void setRobotId(int robotId) {
        this.robotId = (robotId > 0) ? robotId : 0;
    }

    public int getRobotId() {
        return robotId;
    }

    public String getRobotName() {
        return robotName;
    }

    public User getController() {
        return controller;
    }

    public ObjectItem getHeldItem() {
        return heldItem;
    }

    public void assignController(User controller) {
        this.controller = controller;
        System.out.println(controller.getName() + " is now controlling " + robotName);
    }

    @Override
    public void moveTo(int x, int y) {
        this.posX = x;
        this.posY = y;
        this.status = "Moving";
        System.out.println(robotName + " moved to position (" + x + ", " + y + ")");
    }

    @Override
    public boolean pick(ObjectItem item) {
        // Rule 1: Check if controller is assigned
        if (controller == null) {
            System.out.println("Cannot pick item. No user is controlling the robot.");
            return false;
        }
        
        // Rule 2: Check if item is null
        if (item == null) {
            System.out.println("Cannot pick null item.");
            return false;
        }
        
        // Rule 3: Check if robot is already holding something
        if (heldItem != null) {
            System.out.println(robotName + " is already holding " + heldItem.getName());
            return false;
        }
        
        // Rule 4: Check if item is already picked by another robot
        if (item.isPicked()) {
            System.out.println(item.getName() + " is already picked by another robot.");
            return false;
        }
        
        // Rule 5: Check shape - only Cube can be picked
        if (!"Cube".equalsIgnoreCase(item.getShape())) {
            System.out.println(robotName + " can only pick cube-shaped objects. " + 
                               item.getName() + " is a " + item.getShape());
            return false;
        }
        
        // All checks passed - pick the item
        heldItem = item;
        heldItem.markPicked();
        status = "Holding Item";
        System.out.println(robotName + " picked " + item.getName());
        return true;
    }

    @Override
    public boolean drop() {
        if (heldItem == null) {
            System.out.println(robotName + " is not holding any item.");
            return false;
        }
        
        System.out.println(robotName + " dropped " + heldItem.getName());
        heldItem.markDropped();
        heldItem = null;
        status = "Idle";
        return true;
    }

    @Override
    public void returnHome() {
        posX = 0;
        posY = 0;
        status = "Home";
        System.out.println(robotName + " returned home.");
    }

    @Override
    public String getStatus() {
        String controllerName = (controller != null) ? controller.getName() : "No Controller";
        String itemName = (heldItem != null) ? heldItem.getName() : "No Item";
        
        return "Robot: " + robotName + 
               " | Position: (" + posX + ", " + posY + ")" +
               " | Controller: " + controllerName +
               " | Holding: " + itemName +
               " | Status: " + status;
    }

    @Override
    public void displayInfo() {
        System.out.println(getStatus());
    }

    public static int getRobotCount() {
        return robotCount;
    }
}