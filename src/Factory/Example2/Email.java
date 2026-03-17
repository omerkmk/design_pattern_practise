package Factory.Example2;

public class Email implements Notification {
    @Override
    public void sendNotification() {
        System.out.println("Email send notification");
    }

}
