package Lab2.Example3;
import java.util.ArrayList;
import java.util.List;


public class TestPrototypeProblem {
    public static void main(String[] args) {
        List<String> authors = new ArrayList<>();
        authors.add("Author A");

        Book original = new Book("Design Patterns", authors);
        Book cloned = original.clone();

        // Clone'a yazar ekleyelim
        cloned.addAuthor("Author B");

        System.out.println("Original: " + original);
        System.out.println("Cloned  : " + cloned);
    }
}