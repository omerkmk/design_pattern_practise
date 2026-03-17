package Quiz_Practise.SRP;

public class EmailNotification implements Notification {
    Vehicle vehicle;

    public EmailNotification(Vehicle vehicle) {
        this.vehicle = vehicle;
    }
    @Override
    public void sendNotification() {
        System.out.println("Sending email notification for " + vehicle.getModel());


    }
}