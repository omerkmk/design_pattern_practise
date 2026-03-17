package Builder.Example1;

public class Client {
    public static void main(String[] args) {
        LaptopConfig gamingLaptop = new LaptopConfig.Builder()
                .brand("Lenovo")
                .cpu("Intel i7")
                .ram("16 GB")
                .storage("1 TB SSD")
                .gpu("RTX 4060")
                .backlitKeyboard(true)
                .build();

        LaptopConfig officeLaptop = new LaptopConfig.Builder()
                .brand("HP")
                .cpu("Intel i5")
                .storage("512 GB SSD")
                .build();

        System.out.println(gamingLaptop);
        System.out.println(officeLaptop);
    }
}