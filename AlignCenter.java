package lab1sp;

public class AlignCenter implements AlignStrategy {
    @Override
    public void render(Paragraph p) {
        System.out.println("Align Center: " + p.getText());
    }
}
