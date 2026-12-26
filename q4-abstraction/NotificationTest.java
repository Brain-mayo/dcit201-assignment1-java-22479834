// Michael Asante
// Student ID: 22479834
// Question 4: Abstraction

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        // valid SMS
        service.add(new SmsNotification("0241234567", "Your exam results are out. Check the portal."));

        // long SMS (more than 160 characters)
        service.add(new SmsNotification("0241234567",
                "This is a very long SMS message that exceeds one hundred and sixty characters so that we can test the cost calculation properly for multiple segments."));

        // valid email
        service.add(new EmailNotification("ama@university.edu.gh", "Results are ready"));

        // invalid email
        service.add(new EmailNotification("invalid-email", "This email is bad"));

        // valid push
        service.add(new PushNotification("tok_abc123456789", "New announcement"));

        // invalid push token
        service.add(new PushNotification("badtoken", "Invalid token"));

        System.out.println("=== Sending all notifications ===");
        double total = service.sendAll();
        System.out.printf("%nTotal cost of valid notifications: GHS %.2f%n", total);

        System.out.println("\n=== Scheduling ===");
        service.scheduleAll("2026-12-28 09:00");
    }
}
