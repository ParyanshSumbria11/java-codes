import java.util.ArrayList;

public class CS4P7 {
    public static void main(String[] args) {
        int primitiveInt = 42;
        Integer boxedInt = primitiveInt;
        int unboxedInt = boxedInt;

        System.out.println("Primitive int: " + primitiveInt);
        System.out.println("Autoboxed Integer: " + boxedInt);
        System.out.println("Unboxed int: " + unboxedInt);

        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        numbers.add(50);

        int sum = 0;
        for (int num : numbers) {
            sum += num;
        }
        double average = (double) sum / numbers.size();

        System.out.println("ArrayList elements: " + numbers);
        System.out.println("Sum: " + sum);
        System.out.println("Average: " + average);

        int parsedInt = Integer.parseInt("123");
        double parsedDouble = Double.parseDouble("45.67");
        String convertedString = Integer.toString(789);

        System.out.println("Parsed int: " + parsedInt);
        System.out.println("Parsed double: " + parsedDouble);
        System.out.println("Integer to String: " + convertedString);
    }
}
