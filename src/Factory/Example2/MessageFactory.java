package Factory.Example2;



public class MessageFactory {
    public Notification getNotification(String message) {
        if (message.equalsIgnoreCase("SMS")) {
            return new Sms();
        } else if (message.equalsIgnoreCase("EMAİL")) {
            return new Email();
        }
    else  return null;
    }


}
