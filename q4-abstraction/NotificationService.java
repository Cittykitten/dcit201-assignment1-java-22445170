// Name: Emmanuella Esinam Tegah
// Student ID: 22445170
// Question 4: Abstraction

import java.util.ArrayList;
import java.util.List;

public class NotificationService {

    private final List<Notification> notifications = new ArrayList<>();

    public void add(Notification notification) {
        if (notification != null) {
            notifications.add(notification);
        }
    }

    public double sendAll() {
        double totalCost = 0.0;

        for (Notification notification : notifications) {
            if (!notification.isValidRecipient()) {
                System.out.println("[" + notification.getChannel() + "] FAILED to send to '"
                        + notification.getRecipient() + "': invalid recipient.");
                continue;
            }

            notification.send();
            totalCost += notification.getCost();
        }

        return totalCost;
    }

    public void scheduleAll(String dateTime) {
        for (Notification notification : notifications) {
            if (!notification.isValidRecipient()) {
                continue;
            }

            if (notification instanceof Schedulable schedulable) {
                schedulable.schedule(dateTime);
            }
        }
    }
}