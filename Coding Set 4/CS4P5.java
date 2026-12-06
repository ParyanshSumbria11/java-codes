class Box<T> {
    private T value;

    public Box(T value) {
        this.value = value;
    }

    public void setValue(T value) {
        this.value = value;
    }

    public T getValue() {
        return value;
    }
}

public class CS4P5 {
    public static void main(String[] args) {
        Box<Integer> intBox = new Box<>(100);
        Box<String> strBox = new Box<>("Hello Generics");
        Box<Double> doubleBox = new Box<>(99.95);

        System.out.println("Integer Value: " + intBox.getValue());
        System.out.println("String Value: " + strBox.getValue());
        System.out.println("Double Value: " + doubleBox.getValue());

        intBox.setValue(250);
        System.out.println("Updated Integer Value: " + intBox.getValue());
    }
}
