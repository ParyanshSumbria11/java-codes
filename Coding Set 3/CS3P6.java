abstract class Employee {
    protected int id;
    protected String name;

    public Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public abstract double calculateSalary();

    public void displayPayroll() {
        System.out.println("ID: " + id + " | Name: " + name + " | Total Salary: " + calculateSalary());
    }
}

class PermanentEmployee extends Employee {
    private double basicSalary;
    private double allowance;

    public PermanentEmployee(int id, String name, double basicSalary, double allowance) {
        super(id, name);
        this.basicSalary = basicSalary;
        this.allowance = allowance;
    }

    @Override
    public double calculateSalary() {
        return basicSalary + allowance;
    }

    public double calculateSalary(double performanceBonus) {
        return calculateSalary() + performanceBonus;
    }
}

class ContractEmployee extends Employee {
    private int hoursWorked;
    private double hourlyRate;

    public ContractEmployee(int id, String name, int hoursWorked, double hourlyRate) {
        super(id, name);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double calculateSalary() {
        return hoursWorked * hourlyRate;
    }
}

class CommissionEmployee extends Employee {
    private double basePay;
    private double salesAmount;
    private double commissionRate;

    public CommissionEmployee(int id, String name, double basePay, double salesAmount, double commissionRate) {
        super(id, name);
        this.basePay = basePay;
        this.salesAmount = salesAmount;
        this.commissionRate = commissionRate;
    }

    @Override
    public double calculateSalary() {
        return basePay + (salesAmount * commissionRate);
    }
}

public class CS3P6 {
    public static void main(String[] args) {
        PermanentEmployee perm = new PermanentEmployee(1, "Aamir", 50000.0, 10000.0);
        Employee[] staff = {
            perm,
            new ContractEmployee(2, "Sara", 120, 400.0),
            new CommissionEmployee(3, "Bilal", 20000.0, 150000.0, 0.10)
        };

        for (Employee emp : staff) {
            emp.displayPayroll();
        }

        System.out.println("Permanent Employee Salary with Bonus: " + perm.calculateSalary(5000.0));
    }
}
