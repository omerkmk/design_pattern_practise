package Lab1.Q2;

class NotificationService {
    private final Notifier[] notifiers;

    public NotificationService(Notifier... notifiers) {
        this.notifiers = notifiers;
    }

    public void sendRepairNotification(Vehicle vehicle) {
        String message = "Your vehicle repair is completed.";
        System.out.println("Sending repair notification for " + vehicle.getModel());
        for (Notifier notifier : notifiers) {
            notifier.notify(vehicle, message);
        }
    }
}