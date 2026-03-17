package Factory.Example2;

public class Client {
    public static void main(String[] args) {
        MessageFactory messageFactory = new MessageFactory();
        Notification sms = messageFactory.getNotification("EMAİL");
        sms.sendNotification();

    }
}
