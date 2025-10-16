package lab1sp;

public class Paragraph extends Element {
    private String text;
    private AlignStrategy textAlignment;

    public Paragraph(String text) {
        this.text = text;
    }

    public void setAlignStrategy(AlignStrategy strategy) {
        this.textAlignment = strategy;
    }

    @Override
    public void print() {
        if (textAlignment != null)
            textAlignment.render(this);
        else
            System.out.println("Paragraph: " + text);
    }

    public String getText() {
        return text;
    }
}
