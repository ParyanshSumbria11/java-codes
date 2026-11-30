import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

class Employee {
    private int id;
    private String name;
    private String department;
    private double salary;

    public Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }

    @Override
    public String toString() {
        return "ID: " + id + " | Name: " + name + " | Dept: " + department + " | Salary: " + salary;
    }
}

public class CS2P9 {
    private ArrayList<Employee> employees = new ArrayList<>();

    public void addEmployee(Employee emp) {
        employees.add(emp);
    }

    public void sortBySalaryAscending() {
        employees.sort(Comparator.comparingDouble(Employee::getSalary));
    }

    public void sortByNameAlphabetical() {
        employees.sort(Comparator.comparing(Employee::getName, String.CASE_INSENSITIVE_ORDER));
    }

    public void searchByDepartment(String department) {
        System.out.println("Employees in " + department + " department:");
        boolean found = false;
        for (Employee emp : employees) {
            if (emp.getDepartment().equalsIgnoreCase(department)) {
                System.out.println(emp);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No employees found in this department.");
        }
    }

    public void displayTopThreeHighestPaid() {
        List<Employee> sortedList = new ArrayList<>(employees);
        sortedList.sort(Comparator.comparingDouble(Employee::getSalary).reversed());

        System.out.println("Top 3 Highest-Paid Employees:");
        int limit = Math.min(3, sortedList.size());
        for (int i = 0; i < limit; i++) {
            System.out.println(sortedList.get(i));
        }
    }

    public void displayAll() {
        for (Employee emp : employees) {
            System.out.println(emp);
        }
    }

    public static void main(String[] args) {
        CS2P9 directory = new CS2P9();

        directory.addEmployee(new Employee(1, "Zoya", "IT", 75000));
        directory.addEmployee(new Employee(2, "Aamir", "HR", 50000));
        directory.addEmployee(new Employee(3, "Bilal", "IT", 92000));
        directory.addEmployee(new Employee(4, "Sara", "Finance", 84000));
        directory.addEmployee(new Employee(5, "Danish", "HR", 62000));

        System.out.println("Sorted by Salary (Ascending):");
        directory.sortBySalaryAscending();
        directory.displayAll();

        System.out.println("\nSorted by Name (Alphabetical):");
        directory.sortByNameAlphabetical();
        directory.displayAll();

        System.out.println();
        directory.searchByDepartment("IT");

        System.out.println();
        directory.displayTopThreeHighestPaid();
    }
}