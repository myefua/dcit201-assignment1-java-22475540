//Name: Priscilla Efua Nkrumah
//Student ID: 22475540
//Question 4: Abstraction
public class PushNotification extends Notification {
public PushNotification(String recipient, String message) {
     super(recipient, message);
}
// so much overriding
@Override
public String getChannel() {
    return "Push";
    }
@Override
public boolean isValidRecipient() {
    String r = getRecipient();
    return r != null && r.startsWith("tok_") && r.length() >= 12;
    }
// free push here in the spec
@Override
public double getCost() {
     return 0.0;
    }
}