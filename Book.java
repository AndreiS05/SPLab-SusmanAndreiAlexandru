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
        this.tableOfContents = new TableOfContents();
    }

    public void setAuthor(Author author) {
        this.author = author;
    }

    public Chapter addChapter(String name) {
        Chapter chapter = new Chapter(name);
        chapters.add(chapter);
        return chapter;
    }

    public void print() {
        System.out.println("Book: " + title);
        if (author != null) {
            author.print();
        }
        tableOfContents.print();
        for (Chapter c : chapters) {
            c.print();
        }
    }
}
