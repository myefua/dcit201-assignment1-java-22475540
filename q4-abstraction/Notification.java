//Name: Priscilla Efua Nkrumah
//Student ID: 22475540
//Question 4: Abstraction

public abstract class Notification {
    private final String recipient;
    private final String message;
public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
 }
    public String getRecipient() {
        return recipient;
 }
    public String getMessage() {
        return message;
}

public abstract String getChannel();
 public abstract boolean isValidRecipient();
 public abstract double getCost();

public final String send() {
        //making it final so that subclasses can't change stuff
        if (!isValidRecipient()) {
            return "[" + getChannel() + "] has faailed to send to " + recipient + ": this is an invalid recipient!";
        }
     String preview = message.length() > 30
         ? message.substring(0, 30) + "..."
          : message;

        return "[" + getChannel() + "] has been sent to " + recipient + "|" + preview + "|The cost is: GHS " + getCost();
    }
}