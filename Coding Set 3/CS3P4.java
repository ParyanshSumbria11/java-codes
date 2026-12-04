class A {
    void show(Object x) {
        System.out.println("A-Object");
    }
}

class B extends A {
    @Override
    void show(Object x) {
        System.out.println("B-Object");
    }

    void show(String x) {
        System.out.println("B-String");
    }
}

public class CS3P4 {
    public static void main(String[] args) {
        A a = new B();
        String str = "Hello";
        Object obj = "World";

        a.show(str);
        a.show(obj);
        a.show(null);
    }
}
