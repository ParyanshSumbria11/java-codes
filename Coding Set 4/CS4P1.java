abstract class Employee {
    protected String name;
    protected int employeeId;

    public Employee(String name, int employeeId) {
        this.name = name;
        this.employeeId = employeeId;
    }

    public abstract double calculateSalary();

    public void displayDetails() {
        System.out.println("Employee ID: " + employeeId + " | Name: " + name);
    }
}

class PermanentEmployee extends Employee {
    private double basicSalary;
    private double hra;
    private double da;

    public PermanentEmployee(String name, int employeeId, double basicSalary, double hra, double da) {
        super(name, employeeId);
        this.basicSalary = basicSalary;
        this.hra = hra;
        this.da = da;
    }

    @Override
    public double calculateSalary() {
        return basicSalary + hra + da;
    }
}

class ContractEmployee extends Employee {
    private int hoursWorked;
    private double hourlyRate;

    public ContractEmployee(String name, int employeeId, int hoursWorked, double hourlyRate) {
        super(name, employeeId);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double calculateSalary() {
        return hoursWorked * hourlyRate;
    }
}

public class CS4P1 {
    public static void main(String[] args) {
        Employee perm = new PermanentEmployee("Aamir", 101, 50000.0, 10000.0, 5000.0);
        Employee contract = new ContractEmployee("Sara", 102, 160, 400.0);

        perm.displayDetails();
        System.out.println("Calculated Salary: " + perm.calculateSalary());

        System.out.println();

        contract.displayDetails();
        System.out.println("Calculated Salary: " + contract.calculateSalary());
    }
}
