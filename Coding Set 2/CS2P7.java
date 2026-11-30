import java.util.PriorityQueue;
import java.util.Comparator;

class Patient {
    int id;
    String name;
    int priority;
    int arrival;

    Patient(int i, String n, int p, int a) {
        id = i;
        name = n;
        priority = p;
        arrival = a;
    }

    public void display() {
        System.out.println(name + " - Priority " + priority);
    }
}

public class CS2P7 {
    public static void main(String[] args) {

        PriorityQueue<Patient> queue = new PriorityQueue<>(
            Comparator.comparingInt((Patient p) -> p.priority)
                      .thenComparingInt(p -> p.arrival)
        );

        queue.add(new Patient(101, "Patient A", 1, 1));
        queue.add(new Patient(102, "Patient B", 2, 2));
        queue.add(new Patient(103, "Patient C", 1, 3));
        queue.add(new Patient(104, "Patient D", 3, 4));

        System.out.println("Patient Processing Order:");

        while (!queue.isEmpty()) {
            Patient p = queue.poll();
            p.display();
        }
    }
}