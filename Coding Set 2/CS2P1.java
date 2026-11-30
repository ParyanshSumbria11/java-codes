class Student {
    private int rollNo;
    private String name;
    private int m1, m2, m3;

    Student(int r, String n, int a, int b, int c) {
        rollNo = r;
        name = n;
        m1 = a;
        m2 = b;
        m3 = c;
    }

    public int getRollNo() {
        return rollNo;
    }

    public String getName() {
        return name;
    }

    public int calculateTotal() {
        return m1 + m2 + m3;
    }

    public double calculatePercentage() {
        return calculateTotal() / 3.0;
    }

    public String calculateGrade() {
        double p = calculatePercentage();

        if (p >= 90)
            return "A";
        else if (p >= 75)
            return "B";
        else if (p >= 60)
            return "C";
        else
            return "D";
    }

    public void display() {
        System.out.println("Roll Number: " + getRollNo());
        System.out.println("Name: " + getName());
        System.out.println("Total Marks: " + calculateTotal() + " / 300");
        System.out.println("Percentage: " + calculatePercentage() + "%");
        System.out.println("Grade: " + calculateGrade());
    }
}

public class CS2P1 {
    public static void main(String[] args) {
        Student s1 = new Student(101, "Aamir", 80, 85, 90);

        s1.display();
    }
}