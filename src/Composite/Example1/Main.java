package Composite.Example1;

public class Main {
    public static void main(String[] args) {
        Menu drinksMenu = new Menu("Drinks Menu");
        drinksMenu.add(new MenuItem("Cola", 3));
        drinksMenu.add(new MenuItem("Juice", 4));

        Menu mainMenu = new Menu("Main Menu");
        mainMenu.add(new MenuItem("Pizza", 12));
        mainMenu.add(new MenuItem("Burger", 10));
        mainMenu.add(drinksMenu);

        mainMenu.showDetails(); // tek çağrı, hepsi görünür
    }
}