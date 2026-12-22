// Name: DANIEL OBENG BOATENG
// Student ID: 22485558
// Question 4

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

    // Abstract methods have no body: each subclass must write its own
    public abstract String getChannel();

    public abstract boolean isValidRecipient();

    public abstract double getCost();

    // final = every channel sends in exactly this way
    public final String send() {
        if (!isValidRecipient()) {
            return "FAILED: invalid " + getChannel() + " recipient: " + recipient;
        }
        String preview = message;
        if (message.length() > 30) {
            preview = message.substring(0, 30) + "...";
        }
        return getChannel() + " to " + recipient + ": " + preview
                + " (cost: GHS " + String.format("%.2f", getCost()) + ")";
    }
}
