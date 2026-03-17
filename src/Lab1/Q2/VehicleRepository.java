package Lab1.Q2;

public class VehicleRepository {

    public void saveRepairToDatabase(Vehicle vehicle) {
        System.out.println("Saving " + vehicle.getModel() + " details to database.");
        updateRepairHistory(vehicle);
    }

    private void updateRepairHistory(Vehicle vehicle) {
        System.out.println("Updating repair history for " + vehicle.getModel());
    }


}
