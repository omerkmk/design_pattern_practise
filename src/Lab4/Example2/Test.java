package Lab4.Example2;
public class Test {
    public static void main(String[] args) {
        Car c = new Car.CarBuilder().
                setGPS(true).
                setGPS(false).
                setGPS(true).
                build();

        System.out.println(c.toString());
    }
}
