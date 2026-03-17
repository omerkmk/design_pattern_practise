package Lab5.Example1;

public class SportsCarFactory extends CarFactory{
    @Override
    public Car createCar() {
        return new SportsCar();
    }

}
