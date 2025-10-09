package lab1sp;

import java.util.ArrayList;
import java.util.List;

public class SubChapter {
    private String name;
    private List<Object> contents = new ArrayList<>();

    public SubChapter(String name) {
        this.name = name;
    }

    public void addImage(String imageName) {
        contents.add(new Image(imageName));
    }

    public void addParagraph(String text) {
        contents.add(new Paragraph(text));
    }

    public void addTable(String title) {
        contents.add(new Table(title));
    }

    public void print() {
        System.out.println("  SubChapter: " + name);
        for (Object obj : contents) {
            if (obj instanceof Image) {
                ((Image) obj).print();
            } else if (obj instanceof Paragraph) {
                ((Paragraph) obj).print();
            } else if (obj instanceof Table) {
                ((Table) obj).print();
            }
        }
    }
}
