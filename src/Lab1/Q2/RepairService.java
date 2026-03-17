package Lab1.Q2;

public class RepairService {

    Vehicle vehicle;
    public void repair(Vehicle vehicle) {
        System.out.println("Repairing " + vehicle.getModel());
        checkParts(vehicle);
        orderParts(vehicle);
    }

    private void checkParts(Vehicle vehicle) {
        System.out.println("Checking parts for " + vehicle.getModel());
    }

    private void orderParts(Vehicle vehicle) {
        System.out.println("Ordering parts for " + vehicle.getModel());
    }



}
