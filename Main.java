package lab1sp;

public class Main {
    public static void main(String[] args) {
        Book book = new Book("Design Patterns in Java");
        Author author = new Author("Ion Popescu");
        book.setAuthor(author);

        Chapter ch1 = book.addChapter("Introducere");
        SubChapter sc1 = ch1.addSubChapter("Ce este OOP");
        sc1.addParagraph("OOP este un stil de programare.");
        sc1.addImage("oop-diagram.png");

        SubChapter sc2 = ch1.addSubChapter("Istoric");
        sc2.addParagraph("Istoria OOP incepe cu Simula si Smalltalk.");

        Chapter ch2 = book.addChapter("Clase si Obiecte");
        SubChapter sc3 = ch2.addSubChapter("Clase");
        sc3.addParagraph("Clasele definesc structura obiectelor.");
        sc3.addTable("Exemplu de structuri");

        book.print();
    }
}

