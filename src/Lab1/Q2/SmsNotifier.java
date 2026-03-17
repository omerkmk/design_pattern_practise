package Lab1.Q2;

public class SmsNotifier implements Notifier {


    @Override
    public void notify(Vehicle vehicle, String message) {
        System.out.println("Sending email for " + vehicle.getModel() + ": " + message);
    }
}