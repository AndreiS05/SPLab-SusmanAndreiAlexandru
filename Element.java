package lab1sp;

public abstract class Element {
    public abstract void print();
    public void add(Element e) {
        throw new UnsupportedOperationException();
    }
    public void remove(Element e) {
        throw new UnsupportedOperationException();
    }
    public Element get(int index) {
        throw new UnsupportedOperationException();
    }
}

