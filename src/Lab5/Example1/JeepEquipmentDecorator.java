package Lab5.Example1;

public class JeepEquipmentDecorator extends CarDecorator {
   private Car car;

    public JeepEquipmentDecorator(Car car) {
        super(car);
    }

    @Override
    public String getType() {
        return car.getType() + " + Jeep Equipment";
    }

    @Override
    public boolean hasSpecialEquipment() {
        return true; // özel ekipman eklendi → true!
    }
}