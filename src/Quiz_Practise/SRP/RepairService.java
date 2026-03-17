package Quiz_Practise.SRP;

public class RepairService {
    Vehicle vehicle;
    RepairService(Vehicle vehicle) {
    this.vehicle = vehicle;

    }

    public void checkParts() {
        System.out.println("Checking parts for " +vehicle.getModel());
    }

    public void orderParts() {
        System.out.println("Ordering parts for " + vehicle.getModel());
    }

    public void repair() {
        System.out.println("Repairing " + vehicle.getModel());
        checkParts();
        orderParts();
    }

}
