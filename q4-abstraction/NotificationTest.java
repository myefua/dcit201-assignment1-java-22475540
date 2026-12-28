//Name: Priscilla Efua Nkrumah
//Student ID: 22475540
//Question 4: Abstraction
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

// a valid SMS whih is under 160 char
    service.add(new SmsNotification("0244584356", "Don't tell anyone. Your OTP is 201102."));
 //example of valid SMS that is over 160 characters
    String longSms = "Reminder: Your Bolt delivery is waiting outside, you foodie "
                + "Please confirm the code with the rider, and wait for him to input the PIN "
                + "please review the order and confirm that it is correct before accepting it. No refunds okay?";
        service.add(new SmsNotification("0595565765", longSms));
// an invalid SMS recipient that does not start with 0
        service.add(new SmsNotification("+233244567891", "This is an invalid SMS test."));
// for the valid and invalid email people
        service.add(new EmailNotification("student@ug.edu.gh", "Check to see if Assignment 1 repo link received."));
        service.add(new EmailNotification("invalid-email", "Broken email check."));

 // a valid push notification that is not schedulable
    service.add(new PushNotification("tok_9988776655", "New grade posted for STAT 221, check MIS Web oo"));
    double totalCost = service.sendAll();
        System.out.printf(" Here is your total cost (valid notif.): GHS %.2f%n", totalCost);

System.out.println("\nNow scheduling all your valid schedulable notifications:");
        service.scheduleAll("2027-01-01 12:01 AM");
    }
}
