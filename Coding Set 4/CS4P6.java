public class CS4P6 {
    public static <T extends Comparable<T>> T findMaximum(T a, T b, T c) {
        T max = a;
        if (b.compareTo(max) > 0) {
            max = b;
        }
        if (c.compareTo(max) > 0) {
            max = c;
        }
        return max;
    }

    public static void main(String[] args) {
        System.out.println("Max Integer: " + findMaximum(25, 78, 42));
        System.out.println("Max Double: " + findMaximum(12.5, 45.8, 33.2));
        System.out.println("Max String: " + findMaximum("Apple", "Orange", "Banana"));
    }
}
