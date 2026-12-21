
abstract class RobotModule {

    final int moduleId;

    RobotModule(int moduleId) {
        this.moduleId = moduleId;
    }

    void initialize() {
        System.out.println("Module initialized");
    }

    abstract void executeOperation();

    void displayId() {
        System.out.println("Module ID: " + moduleId);
    }
}

class Navigation extends RobotModule {

    Navigation(int id) {
        super(id);
    }

    @Override
    void executeOperation() {
        System.out.println("Robot is navigating");
    }
}

class ObjectDetection extends RobotModule {

    ObjectDetection(int id) {
        super(id);
    }

    @Override
    void executeOperation() {
        System.out.println("Detecting nearby objects");
    }
}

class ObstacleAvoidance extends RobotModule {

    ObstacleAvoidance(int id) {
        super(id);
    }

    @Override
    void executeOperation() {
        System.out.println("Avoiding obstacles");
    }
}

public class robotSys {
    public static void main(String[] args) {

        Navigation n = new Navigation(101);
        ObjectDetection o = new ObjectDetection(102);
        ObstacleAvoidance a = new ObstacleAvoidance(103);

        System.out.println("Navigation Module");
        n.displayId();
        n.initialize();
        n.executeOperation();

        System.out.println("\nObject Detection Module");
        o.displayId();
        o.initialize();
        o.executeOperation();

        System.out.println("\nObstacle Avoidance Module");
        a.displayId();
        a.initialize();
        a.executeOperation();
    }
}
