
public class Main {

    public static void main(String[] args) {
        Box<String> box = new Box<>("Hello, World!");
        Box<Integer> box2 = new Box<>(7);
        box = new Box<>("Hello, World!");
        System.out.println(box.getValue());
        System.out.println(box2.getValue());
    }
}

class Box<T> {

    private T value;

    public Box(T value) {
        this.value = value;
    }

    public T getValue() {
        return value;
    }
}
