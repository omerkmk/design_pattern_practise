package Builder.Example1;


public class LaptopConfig {
    private final String brand;
    private final String cpu;
    private final String ram;
    private final String storage;
    private final String gpu;
    private final boolean backlitKeyboard;

    private LaptopConfig(Builder builder) {
        this.brand = builder.brand;
        this.cpu = builder.cpu;
        this.ram = builder.ram;
        this.storage = builder.storage;
        this.gpu = builder.gpu;
        this.backlitKeyboard = builder.backlitKeyboard;
    }

    @Override
    public String toString() {
        return "LaptopConfig{" +
                "brand='" + brand + '\'' +
                ", cpu='" + cpu + '\'' +
                ", ram='" + ram + '\'' +
                ", storage='" + storage + '\'' +
                ", gpu='" + gpu + '\'' +
                ", backlitKeyboard=" + backlitKeyboard +
                '}';
    }

    public static class Builder {
        private String brand;
        private String cpu;
        private String ram;
        private String storage;
        private String gpu;
        private boolean backlitKeyboard;

        public Builder brand(String brand) {
            this.brand = brand;
            return this;
        }

        public Builder cpu(String cpu) {
            this.cpu = cpu;
            return this;
        }

        public Builder ram(String ram) {
            this.ram = ram;
            return this;
        }

        public Builder storage(String storage) {
            this.storage = storage;
            return this;
        }

        public Builder gpu(String gpu) {
            this.gpu = gpu;
            return this;
        }

        public Builder backlitKeyboard(boolean backlitKeyboard) {
            this.backlitKeyboard = backlitKeyboard;
            return this;
        }

        public LaptopConfig build() {
            if (brand == null || brand.trim().isEmpty()) {
                throw new IllegalStateException("brand zorunludur.");
            }
            if (cpu == null || cpu.trim().isEmpty()) {
                throw new IllegalStateException("cpu zorunludur.");
            }
            return new LaptopConfig(this);
        }
    }
}
