package lab1sp;

import java.util.ArrayList;
import java.util.List;

public class Book {
    private String title;
    private Author author;
    private TableOfContents tableOfContents;
    private List<Chapter> chapters = new ArrayList<>();

    public Book(String title) {
        this.title = title;
    }

    public void addAuthor(Author author) {
        this.author = author;
    }

    public int addChapter(String name) {
        Chapter chapter = new Chapter(name);
        chapters.add(chapter);
        return chapters.indexOf(chapter);
    }

    public Chapter getChapter(int index) {
        return chapters.get(index);
    }

    public void print() {
        System.out.println("Book: " + title);
        if (author != null)
            author.print();
        if (tableOfContents != null)
            tableOfContents.print();
        for (Chapter ch : chapters)
            ch.print();
    }
}

