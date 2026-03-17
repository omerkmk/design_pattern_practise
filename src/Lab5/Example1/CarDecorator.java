package Lab5.Example1;

public class CarDecorator implements Car {

    private Car car;

    public CarDecorator(Car car) {
        this.car = car;
    }

    @Override
    public String getType() {
        return car.getType() + " + Sports Equipment";
    }

    @Override
    public boolean hasSpecialEquipment() {
        return true; // özel ekipman eklendi → true!
    }


}
