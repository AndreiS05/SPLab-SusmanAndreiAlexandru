package lab1sp;

import java.util.ArrayList;
import java.util.List;

public class Chapter {
    private String name;
    private List<SubChapter> subChapters = new ArrayList<>();

    public Chapter(String name) {
        this.name = name;
    }

    public SubChapter addSubChapter(String name) {
        SubChapter subChapter = new SubChapter(name);
        subChapters.add(subChapter);
        return subChapter;
    }

    public void print() {
        System.out.println("Chapter: " + name);
        for (SubChapter sc : subChapters) {
            sc.print();
        }
    }
}
