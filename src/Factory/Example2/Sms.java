package Factory.Example2;

public class Sms implements Notification{
    @Override
    public void sendNotification() {
        System.out.println("SMS Notification");
    }
}
