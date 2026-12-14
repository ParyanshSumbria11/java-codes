class Calculator<T extends Number> {
    private T num1;
    private T num2;

    public Calculator(T num1, T num2) {
        this.num1 = num1;
        this.num2 = num2;
    }

    public double add() {
        return num1.doubleValue() + num2.doubleValue();
    }

    public double subtract() {
        return num1.doubleValue() - num2.doubleValue();
    }

    public double multiply() {
        return num1.doubleValue() * num2.doubleValue();
    }

    public double divide() {
        if (num2.doubleValue() == 0.0) {
            throw new ArithmeticException("Cannot divide by zero.");
        }
        return num1.doubleValue() / num2.doubleValue();
    }

    public void displayOperations() {
        System.out.println("Numbers: " + num1 + " and " + num2);
        System.out.println("Addition: " + add());
        System.out.println("Subtraction: " + subtract());
        System.out.println("Multiplication: " + multiply());
        try {
            System.out.println("Division: " + divide());
        } catch (ArithmeticException e) {
            System.out.println("Division Error: " + e.getMessage());
        }
    }
}

public class CS5P1 {
    public static void main(String[] args) {
        Calculator<Integer> intCalc = new Calculator<>(20, 5);
        System.out.println("Integer Operations:");
        intCalc.displayOperations();

        System.out.println();

        Calculator<Double> doubleCalc = new Calculator<>(15.5, 2.5);
        System.out.println("Double Operations:");
        doubleCalc.displayOperations();

        System.out.println();

        Calculator<Integer> zeroDivCalc = new Calculator<>(10, 0);
        System.out.println("Division by Zero Test:");
        zeroDivCalc.displayOperations();
    }
}
