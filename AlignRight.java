package lab1sp;

public class AlignRight implements AlignStrategy {
    @Override
    public void render(Paragraph p) {
        System.out.println("Align Right: " + p.getText());
    }
}
