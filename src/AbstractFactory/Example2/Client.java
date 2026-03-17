package AbstractFactory.Example2;

public class Client {
    public static void main(String[] args) {
        GuiFactory light = new LightThemeFactory();

        Button button = light.createButton();
        Checkbox checkbox = light.createCheckbox();

        button.printButton();
        checkbox.printCheckbox();
    }
}