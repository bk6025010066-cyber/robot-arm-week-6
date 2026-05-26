package armrobot.interfaces;

import armrobot.model.ObjectItem;

public interface ItemSearchable {
    ObjectItem searchItemById(int itemId);
}