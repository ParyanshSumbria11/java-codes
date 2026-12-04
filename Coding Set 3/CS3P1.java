class Person {
    protected String name;
    protected int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
        System.out.println("Person constructor executed");
    }
}

class Employee extends Person {
    protected int employeeId;
    protected double salary;

    public Employee(String name, int age, int employeeId, double salary) {
        super(name, age);
        this.employeeId = employeeId;
        this.salary = salary;
        System.out.println("Employee constructor executed");
    }
}

class Developer extends Employee {
    private String programmingLanguage;
    private String projectName;

    public Developer(String name, int age, int employeeId, double salary, String programmingLanguage, String projectName) {
        super(name, age, employeeId, salary);
        this.programmingLanguage = programmingLanguage;
        this.projectName = projectName;
        System.out.println("Developer constructor executed");
    }

    public void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Salary: " + salary);
        System.out.println("Language: " + programmingLanguage);
        System.out.println("Project: " + projectName);
    }
}

public class CS3P1 {
    public static void main(String[] args) {
        Developer dev = new Developer("Aamir", 28, 101, 85000.0, "Java", "Cloud Migration");
        System.out.println();
        dev.displayDetails();
    }
}
