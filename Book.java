package lab1sp;

import java.util.ArrayList;
import java.util.List;

public class Book extends Section {
    private List<Author> authors = new ArrayList<>();

    public Book(String title) {
        super(title);
    }

    public void addAuthor(Author a) {
        authors.add(a);
    }

    @Override
    public void print() {
        System.out.println("Book: " + title);
        for (Author a : authors) {
            a.print();
        }
        super.print();
    }
}

