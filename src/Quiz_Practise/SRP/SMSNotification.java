package Quiz_Practise.SRP;

public class SMSNotification implements Notification {
        Vehicle vehicle;

    SMSNotification (Vehicle vehicle) {
            this.vehicle = vehicle;

        }

    @Override
    public void sendNotification() {
        System.out.println("Sending SMS notification for " + vehicle.getModel());



    }
}
