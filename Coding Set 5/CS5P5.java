class Pair<K, V> {
    private K key;
    private V value;

    public Pair(K key, V value) {
        this.key = key;
        this.value = value;
    }

    public K getKey() {
        return key;
    }

    public V getValue() {
        return value;
    }
}

public class CS5P5 {
    public static void main(String[] args) {
        Pair<Integer, String> student = new Pair<>(101, "Aamir");
        Pair<String, Double> employee = new Pair<>("EMP501", 65000.0);

        System.out.println("Student -> Roll Number: " + student.getKey() + ", Name: " + student.getValue());
        System.out.println("Employee -> Employee ID: " + employee.getKey() + ", Salary: " + employee.getValue());
    }
}
