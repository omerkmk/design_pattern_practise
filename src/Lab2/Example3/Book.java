package Lab2.Example3;

import java.util.ArrayList;
import java.util.List;

class Book implements Cloneable {
    private String title;
    private List<String> authors;

    public Book(String title, List<String> authors) {
        this.title = title;
        this.authors = authors;
    }

    public void addAuthor(String author) {
        authors.add(author);
    }

    public String getTitle() {
        return title;
    }

    public List<String> getAuthors() {
        return authors;
    }

    @Override
    public Book clone() {
        try {
            return (Book) super.clone(); // SHALLOW COPY
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public String toString() {
        return "Book{title='" + title + "', authors=" + authors + "}";
    }
}
