// Name: DANIEL OBENG BOATENG
// Student ID: 22485558
// Question 4

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        // "a".repeat(200) makes a 200-character message
        String longMessage = "Reminder: " + "a".repeat(200);

        service.add(new SmsNotification("0241234567", "Class starts at 8am"));
        service.add(new SmsNotification("0209876543", longMessage));
        service.add(new EmailNotification("student@st.ug.edu.gh", "Your assignment one deadline is approaching fast"));
        service.add(new PushNotification("tok_abc12345", "New results posted"));
        service.add(new SmsNotification("12345", "Invalid number test"));
        service.add(new EmailNotification("student.ug@edu", "Invalid email test"));
        service.add(new PushNotification("tok_1", "Invalid token test"));

        double total = service.sendAll();
        System.out.println("Total cost: GHS " + String.format("%.2f", total));

        service.scheduleAll("2027-01-15 09:00");
    }
}
