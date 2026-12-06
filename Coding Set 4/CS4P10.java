class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}

class Student {
    private String name;
    private int age;

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void checkEligibility() throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Student " + name + " (Age: " + age + ") is not eligible. Minimum age is 18.");
        }
        System.out.println("Student is Eligible (" + name + ", Age: " + age + ")");
    }
}

public class CS4P10 {
    public static void main(String[] args) {
        Student s1 = new Student("Aamir", 20);
        Student s2 = new Student("Zoya", 16);

        try {
            s1.checkEligibility();
            s2.checkEligibility();
        } catch (InvalidAgeException e) {
            System.out.println("Eligibility Exception: " + e.getMessage());
        }
    }
}
