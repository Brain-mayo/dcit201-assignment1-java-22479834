// Michael Asante
// Student ID: 22479834
// Question 4: Abstraction

public class SmsNotification extends Notification implements Schedulable {

    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        String phone = getRecipient();
        return phone != null && phone.matches("0\\d{9}");
    }

    @Override
    public double getCost() {
        int length = getMessage().length();
        // 0.05 per 160 characters (or part of 160)
        int segments = (int) Math.ceil(length / 160.0);
        return segments * 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        return "SMS to " + getRecipient() + " scheduled for " + dateTime;
    }
}