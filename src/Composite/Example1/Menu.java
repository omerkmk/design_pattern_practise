package Composite.Example1;

import java.util.ArrayList;
import java.util.List;

public class Menu implements Item {
    private String name;
    private List<Item> items = new ArrayList<>();

    public Menu(String name) {
        this.name = name;
    }

    public void add(Item item) { items.add(item); }
    public void remove(Item item) { items.remove(item); }

    @Override
    public void showDetails() {
        System.out.println("Menu: " + name);
        for (Item item : items) {
            item.showDetails();
        }
    }
}