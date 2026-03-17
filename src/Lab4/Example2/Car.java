package Lab4.Example2;

public class Car {
    private final boolean airConditioning;
    private final boolean sunroof;
    private final boolean GPS;

    private Car(CarBuilder builder) {
        this.airConditioning = builder.airConditioning;
        this.sunroof = builder.sunroof;
        this.GPS = builder.GPS;
    }

    @Override
    public String toString() {
        return "Araba Özellikleri: [Klima: " + airConditioning +
                ", Sunroof: " + sunroof + ", GPS: " + GPS + "]";
    }

    public static class CarBuilder implements Builder {
        private boolean airConditioning;
        private boolean sunroof;
        private boolean GPS;

        @Override
        public CarBuilder setAirConditioning(boolean airConditioning) {
            this.airConditioning = airConditioning;
            return this;
        }

        @Override
        public CarBuilder setSunroof(boolean sunroof) {
            this.sunroof = sunroof;
            return this;
        }

        @Override
        public CarBuilder setGPS(boolean GPS) {
            this.GPS = GPS;
            return this;
        }

        public Car build() {
            return new Car(this);
        }
    }
}