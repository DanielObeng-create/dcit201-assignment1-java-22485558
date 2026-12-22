public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0241234567", "Your registration is confirmed."));
        service.add(new EmailNotification("student@example.com", "Your lecture schedule is ready."));
        service.add(new PushNotification("tok_123456789", "A new notice is available."));
        service.add(new SmsNotification("12345", "This SMS has an invalid recipient."));

        String longMessage = "This is a long SMS message designed to exceed one hundred and sixty "
                + "characters. It demonstrates that the notification service charges for each "
                + "part of one hundred and sixty characters or any fraction of that part.";
        service.add(new SmsNotification("0559876543", longMessage));

        double totalCost = service.sendAll();
        System.out.printf("%nTotal cost of valid notifications: GHS %.2f%n", totalCost);

        System.out.println("\nScheduling valid schedulable notifications:");
        service.scheduleAll("2026-12-23 10:00");
    }
}
