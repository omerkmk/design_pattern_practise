package AbstractFactory.Example1;


public class Client {
    public static void main(String[] args) {
        // Senaryo: işletim sistemine göre factory seçiyoruz
        String osType = "WINDOWS"; // "MAC" de olabilir

        GUIFactory factory;

        if (osType.equalsIgnoreCase("WINDOWS")) {
            factory = new WindowsFactory();
        } else {
            factory = new MacFactory();
        }

        Application app = new Application(factory);
        app.render();
    }
}