//Name: Priscilla Efua Nkrumah
//Student ID: 22475540
//Question 4: Abstraction
import java.util.ArrayList;
import java.util.List;

public class NotificationService {
    //we need something to hold all queued alerts
private final List<Notification> notifications = new ArrayList<>();
 public void add(Notification notification) {
     if (notification != null) {
     notifications.add(notification);
        }
    }
    //still need to work on formatting

public double sendAll() {
     double totalCost = 0.0;
    for (Notification n : notifications) {
            System.out.println(n.send());
         if (n.isValidRecipient()) {
                totalCost += n.getCost();
            }//you have to bill only the valid notifs
        }
        return totalCost;
    }
public void scheduleAll(String dateTime) {
    for (Notification n : notifications) {
            //skipping items that are not valid and push notifs
        if (n.isValidRecipient() && n instanceof Schedulable) {
                Schedulable schedulable = (Schedulable) n;
                System.out.println(schedulable.schedule(dateTime));
        }
    }
 }
}