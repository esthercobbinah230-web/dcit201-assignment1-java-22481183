// Esther Ewurama Cobbinah | Student ID: 22481183 | Question 4
import java.util.Locale;

public class NotificationTest {
    public static void main(String[] args) {
        StringBuilder longMessage = new StringBuilder("Exam timetable update is ready");
        while (longMessage.length() <= 160) {
            longMessage.append(" Please check the student portal. ");
        }

        NotificationService service = new NotificationService();
        service.add(new SmsNotification("0241234567", longMessage.toString()));
        service.add(new EmailNotification("esther@example.com", "Registration is confirmed."));
        service.add(new PushNotification("tok_1234567890", "New campus notice."));
        service.add(new SmsNotification("12345", "This number is invalid."));

        double totalCost = service.sendAll();
        System.out.printf(Locale.US, "Total notification cost: GHS %.2f%n", totalCost);
        service.scheduleAll("2026-12-29 09:00");
    }
}
