package armrobot.interfaces;

import armrobot.model.ObjectItem;

public interface Controllable {
    void moveTo(int x, int y);
    boolean pick(ObjectItem item);
    boolean drop();
    void returnHome();
    String getStatus();
}