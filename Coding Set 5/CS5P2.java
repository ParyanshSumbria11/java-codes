class Box<T> {
    private T value;

    public void setValue(T value) {
        this.value = value;
    }

    public T getValue() {
        return value;
    }
}

public class CS5P2 {
    public static void main(String[] args) {
        Box<Integer> intBox = new Box<>();
        intBox.setValue(42);

        Box<String> strBox = new Box<>();
        strBox.setValue("Java Generics");

        Box<Double> doubleBox = new Box<>();
        doubleBox.setValue(98.6);

        System.out.println("Integer Box Value: " + intBox.getValue());
        System.out.println("String Box Value: " + strBox.getValue());
        System.out.println("Double Box Value: " + doubleBox.getValue());
    }
}
