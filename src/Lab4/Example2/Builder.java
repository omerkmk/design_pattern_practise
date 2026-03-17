package Lab4.Example2;

public interface Builder {
    Builder setAirConditioning(boolean airConditioning);
    Builder setSunroof(boolean sunroof);
    Builder setGPS(boolean GPS);
    Car build();
}