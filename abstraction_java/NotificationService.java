//Dominic Kwabena Afum-Asifu
//2245751
// Q4
public class NotificationService {

    private Notification[] notifications;
    private int count;

    public NotificationService() {
        notifications = new Notification[100];
        count = 0;
    }

    // Add notification
    public void add(Notification notification) {
        if (count < notifications.length) {
            notifications[count] = notification;
            count++;
        } else {
            System.out.println("Notification storage is full.");
        }
    }

    // Send all notifications
    public double sendAll() {
        double totalCost = 0;

        for (int i = 0; i < count; i++) {
            Notification n = notifications[i];

            System.out.println(n.send());

            if (n.isValidRecipient()) {
                totalCost += n.getCost();
            }
        }

        return totalCost;
    }

    // Schedule valid notifications
    public void scheduleAll(String dateTime) {

        for (int i = 0; i < count; i++) {
            Notification n = notifications[i];

            if (n.isValidRecipient()
                    && n instanceof Schedulable s) {

                System.out.println(s.schedule(dateTime));
            }
        }
    }
}

