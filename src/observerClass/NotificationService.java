package observerClass;

import java.util.ArrayList;
import java.util.List;


import Interface.Observer;

public class NotificationService implements Observer {
    private List<String> notifications = new ArrayList<>();
    
    @Override
    public void update(String message) {
        notifications.add("[NotificationService] " + message);
        System.out.println("[NotificationService] New notification: " + message);
    }
    
    public List<String> getAllNotifications() {
        return notifications;
    }
}

