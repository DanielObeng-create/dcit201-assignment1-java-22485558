public class SmsNotification extends Notification implements Schedulable {
    private static final double COST_PER_PART = 0.05;
    private static final int CHARACTERS_PER_PART = 160;

    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        return getRecipient() != null && getRecipient().matches("0\\d{9}");
    }

    @Override
    public double getCost() {
        int length = getMessage().length();
        int parts = (int) Math.ceil(length / (double) CHARACTERS_PER_PART);
        return parts * COST_PER_PART;
    }

    @Override
    public String schedule(String dateTime) {
        return "SMS to " + getRecipient() + " scheduled for " + dateTime;
    }
}
