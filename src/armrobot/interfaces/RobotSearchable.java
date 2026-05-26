package armrobot.interfaces;

import armrobot.model.RobotArm;

public interface RobotSearchable {
    RobotArm searchRobotById(int robotId);
}