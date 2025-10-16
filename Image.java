package lab1sp;

public class Image extends Element {
    private String url;
    private String content;

    public Image(String url) {
        this.url = url;
        this.content = "Image content for " + url;
    }

    @Override
    public void print() {
        System.out.println("Image: " + url);
    }
}

