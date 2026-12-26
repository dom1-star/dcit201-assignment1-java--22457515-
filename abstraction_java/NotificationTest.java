//Dominic Kwabena Afum-Asifu
//2245751
// Q4
public class NotificationTest {

    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        service.add(new SmsNotification(
                "0241234567",
                "Your examination timetable is now available."
        ));

        service.add(new SmsNotification(
                "0551234567",
                "Dear student, please be informed that the "
                        + "faculty examination will begin next Monday. "
                        + "All students are expected to arrive early "
                        + "and bring their identification cards and "
                        + "necessary examination materials."
        ));

        service.add(new SmsNotification(
                "12345",
                "This is an invalid phone number."
        ));

        service.add(new EmailNotification(
                "student@gmail.com",
                "Your semester results have been released."
        ));

        service.add(new PushNotification(
                "tok_123456789",
                "You have a new notification from the faculty."
        ));

        System.out.println("===== SENDING NOTIFICATIONS =====");

        double total = service.sendAll();

        System.out.println("\nTotal Notification Cost: GHS "
                + String.format("%.2f", total));

        System.out.println("\n===== SCHEDULING NOTIFICATIONS =====");

        service.scheduleAll("2027-01-05 09:00 AM");
    }
}
