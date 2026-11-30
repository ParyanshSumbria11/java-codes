class Employee {
    private int id;
    private String name;
    private double basicSalary;

    Employee(int i, String n, double s) {
        id = i;
        name = n;
        basicSalary = s;
    }

    public double calculateHRA() {
        return basicSalary * 0.20;
    }

    public double calculateDA() {
        return basicSalary * 0.10;
    }

    public double calculateBonus() {
        if (basicSalary > 50000)
            return basicSalary * 0.05;
        else
            return 0;
    }

    public double calculateGrossSalary() {
        return basicSalary + calculateHRA()
                + calculateDA() + calculateBonus();
    }

    public String getName() {
        return name;
    }

    public void display() {
        System.out.println("\nEmployee ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Basic Salary: " + basicSalary);
        System.out.println("HRA: " + calculateHRA());
        System.out.println("DA: " + calculateDA());
        System.out.println("Bonus: " + calculateBonus());
        System.out.println("Gross Salary: " + calculateGrossSalary());
    }

    public static Employee compare(Employee e1, Employee e2) {
        if (e1.calculateGrossSalary() > e2.calculateGrossSalary())
            return e1;
        else
            return e2;
    }
}

public class CS2P3 {
    public static void main(String[] args) {
        Employee e1 = new Employee(101, "Aamir", 40000);
        Employee e2 = new Employee(102, "Sara", 60000);
        Employee e3 = new Employee(103, "Rahul", 50000);

        e1.display();
        e2.display();
        e3.display();

        Employee highest = Employee.compare(e1, e2);
        highest = Employee.compare(highest, e3);

        System.out.println("\nEmployee with Highest Gross Salary: "
                + highest.getName());
    }
}