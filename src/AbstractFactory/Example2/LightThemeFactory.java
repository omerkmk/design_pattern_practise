package AbstractFactory.Example2;

public class LightThemeFactory implements  GuiFactory{

    @Override
    public Button createButton() {
        return new LightThemeButton();
    }

    @Override
    public Checkbox createCheckbox() {
        return new LightCheckbox();
    }
}
