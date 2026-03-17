package AbstractFactory.Example2;

public class DarkThemeFactory implements GuiFactory {
    @Override
    public Button createButton() {
        return new DarkThemeButton();
    }

    @Override
    public Checkbox createCheckbox() {
       return new DarkCheckBox();
    }
}
