// Michael Asante
// Student ID: 22479834
// Question 4: Abstraction

public class EmailNotification extends Notification implements Schedulable {

    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Email";
    }

    @Override
    public boolean isValidRecipient() {
        String email = getRecipient();
        if (email == null) return false;

        int atPosition = email.indexOf('@');
        // must have @ and a . somewhere after the @
        return atPosition > 0 && email.indexOf('.', atPosition) > atPosition;
    }

    @Override
    public double getCost() {
        return 0.0;   // email is free
    }

    @Override
    public String schedule(String dateTime) {
        return "Email to " + getRecipient() + " scheduled for " + dateTime;
    }
}