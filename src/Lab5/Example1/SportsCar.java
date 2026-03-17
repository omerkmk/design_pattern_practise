package Lab5.Example1;

public class SportsCar implements Car {
    private boolean specialEquipment = false;

    @Override
    public String getType() {
        return "Sports";
    }

    @Override
    public boolean hasSpecialEquipment() {
        return specialEquipment;
    }
    public void setSpecialEquipment(boolean specialEquipment) {
        this.specialEquipment = specialEquipment;
    }


}
