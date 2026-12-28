//Name: Priscilla Efua Nkrumah
//Student ID: 22475540
//Question 4: Abstraction

public class SmsNotification extends Notification implements Schedulable {
  public SmsNotification(String recipient, String message) {
    super(recipient, message);
    }

@Override
    public String getChannel() {
        return " Lé SMS!";
    }
//overriding againnn
 @Override
    public boolean isValidRecipient() {
    String r = getRecipient();
        if (r == null || r.length() != 10 || !r.startsWith("0")) {
            return false;
        }
        for (int i = 0; i < r.length(); i++) {
            if (!Character.isDigit(r.charAt(i))) {
                return false;
            }
        }
        return true;
    }
 @Override
    public double getCost() {
     int len = getMessage().length();
        if (len == 0) {
            return 0.0;
    }
    //bit of math here, but i'm rounding up so any partial block of 160-char still gives me a bill of 5 pesewas
        int parts = (len + 159) / 160;
     return parts * 0.05;
}
 @Override
    public String schedule(String dateTime) {
        return "[ This SMS] is scheduled for " + getRecipient() + " at " + dateTime;
    }
}