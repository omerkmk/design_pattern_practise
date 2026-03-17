package Quiz_Practise.SRP;

public class History {
    Vehicle vehicle;

    History(Vehicle vehicle) {
        this.vehicle = vehicle;

    }

    public void saveToDatabase() {
        System.out.println("Saving " +vehicle.getModel() + " details to database.");
        updateRepairHistory();
    }

    public void updateRepairHistory() {
        System.out.println("Updating repair history for " + vehicle.getModel());
    }


}
