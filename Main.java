package lab1sp;

public class Main {
    public static void main(String[] args) {
        Book book = new Book("Design Patterns in Java");
        Author author = new Author("Gamma");
        book.addAuthor(author);

        int indexChapter = book.addChapter("Introduction");
        Chapter chapter = book.getChapter(indexChapter);
        SubChapter sc = chapter.addSubChapter("Getting Started");

        sc.addElement(new Paragraph("This is an introductory paragraph."));
        sc.addElement(new Image("figure1.png"));
        sc.addElement(new Table("Table 1.1"));

        book.print();
    }
}
