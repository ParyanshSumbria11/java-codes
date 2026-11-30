import java.util.ArrayList;
import java.util.HashMap;

class Course {
    String code;
    String name;
    int capacity;

    Course(String c, String n, int cap) {
        code = c;
        name = n;
        capacity = cap;
    }
}

class Student {
    String id;
    String name;

    Student(String i, String n) {
        id = i;
        name = n;
    }

    public void display() {
        System.out.println(id + " " + name);
    }
}

public class CS2P8 {

    static HashMap<String, Course> courses = new HashMap<>();

    static HashMap<String, ArrayList<Student>> registrations =
            new HashMap<>();

    static void addCourse(Course c) {

        if (courses.containsKey(c.code)) {
            System.out.println("Course already exists");
        } else {
            courses.put(c.code, c);
            registrations.put(c.code, new ArrayList<Student>());

            System.out.println("Course added: " + c.name);
        }
    }

    static void registerStudent(String code, Student s) {

        if (!courses.containsKey(code)) {
            System.out.println("Course not found");
            return;
        }

        ArrayList<Student> list = registrations.get(code);

        for (Student st : list) {
            if (st.id.equals(s.id)) {
                System.out.println("Student already registered");
                return;
            }
        }

        if (list.size() >= courses.get(code).capacity) {
            System.out.println("Course is full");
            return;
        }

        list.add(s);
        System.out.println(s.name + " registered successfully");
    }

    static void displayStudents(String code) {

        if (!courses.containsKey(code)) {
            System.out.println("Course not found");
            return;
        }

        ArrayList<Student> list = registrations.get(code);

        for (Student s : list) {
            s.display();
        }
    }

    public static void main(String[] args) {

        addCourse(new Course("C101", "Java", 2));
        addCourse(new Course("C102", "Python", 3));

        Student s1 = new Student("101", "Aamir");
        Student s2 = new Student("102", "Sara");
        Student s3 = new Student("103", "Rahul");

        registerStudent("C101", s1);
        registerStudent("C101", s2);
        registerStudent("C101", s1);
        registerStudent("C101", s3);

        registerStudent("C102", s1);

        System.out.println("\nStudents in Java Course:");
        displayStudents("C101");

        System.out.println("\nStudents in Python Course:");
        displayStudents("C102");
    }
}