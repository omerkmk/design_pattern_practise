package Lab5.Example1;

public class JeepFactory extends CarFactory {
    @Override
    public Car createCar() {
        return new Jeep();
    }
}
