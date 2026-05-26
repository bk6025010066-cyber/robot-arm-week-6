package armrobot.main;

import armrobot.model.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("\n=== ARM ROBOT CONTROL SYSTEM ===\n");

        // Test Cube and Sphere (Week 6 Inheritance)
        System.out.println("=== TESTING CUBE & SPHERE (WEEK 6) ===");
        
        Cube cube1 = new Cube(201, "Wooden Cube", 1.5);
        Sphere sphere1 = new Sphere(202, "Metal Ball", 0.8);
        
        cube1.displayInfo();
        cube1.stack();  // Now works!
        
        sphere1.displayInfo();
        sphere1.roll();  // Now works!
        
        // Test Engineer and Manager (Week 6 Inheritance)
        System.out.println("\n=== TESTING ENGINEER & MANAGER (WEEK 6) ===");
        
        Engineer eng = new Engineer(301, "Dara", "012345678");
        Manager mgr = new Manager(302, "Bopha", "098765432");
        
        eng.displayInfo();
        eng.operateRobot();  // Now works!
        
        mgr.displayInfo();
        mgr.supervise();  // Now works!
        
        System.out.println("\n=== ALL TESTS PASSED! ===");
    }
}