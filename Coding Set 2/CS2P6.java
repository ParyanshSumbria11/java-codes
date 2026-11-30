import java.util.HashSet;
import java.util.Objects;

class Student {
    private int registrationNumber;
    private String name;

    public Student(int registrationNumber, String name) {
        this.registrationNumber = registrationNumber;
        this.name = name;
    }

    public int getRegistrationNumber() {
        return registrationNumber;
    }

    public String getName() {
        return name;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Student student = (Student) obj;
        return registrationNumber == student.registrationNumber;
    }

    @Override
    public int hashCode() {
        return Objects.hash(registrationNumber);
    }

    @Override
    public String toString() {
        return "Reg No: " + registrationNumber + " | Name: " + name;
    }
}

public class CS2P6 {
    public static void main(String[] args) {
        HashSet<Student> registeredStudents = new HashSet<>();

        Student s1 = new Student(101, "Aamir");
        Student s2 = new Student(101, "Aamir Khan");
        Student s3 = new Student(102, "Sara");
        Student s4 = new Student(103, "Zoya");

        registeredStudents.add(s1);
        registeredStudents.add(s2);
        registeredStudents.add(s3);
        registeredStudents.add(s4);

        System.out.println("Registered Students:");
        for (Student s : registeredStudents) {
            System.out.println(s);
        }

        Student checkStudent = new Student(102, "Sara");
        System.out.println("\nIs Reg No 102 registered? " + registeredStudents.contains(checkStudent));

        Student unregisteredStudent = new Student(105, "Bilal");
        System.out.println("Is Reg No 105 registered? " + registeredStudents.contains(unregisteredStudent));
    }
}