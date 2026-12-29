// Esther Ewurama Cobbinah 
// Student ID: 22481183 
// Question 4
import java.util.Locale;

public abstract class Notification {
    private final String recipient;
    private final String message;

    public Notification(String recipient, String message) {
        if (message == null) {
            throw new IllegalArgumentException("Message cannot be null.");
        }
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
        if (!isValidRecipient()) {
            return "FAILED: invalid " + getChannel() + " recipient: " + recipient;
        }

        String preview = message;
        if (message.length() > 30) {
            preview = message.substring(0, 30) + "...";
        }
        return String.format(Locale.US, "%s to %s: %s | Cost: GHS %.2f",
                getChannel(), recipient, preview, getCost());
    }
}
