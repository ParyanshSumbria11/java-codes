import java.util.ArrayList;

class Stack<T> {
    private ArrayList<T> items = new ArrayList<>();

    public void push(T item) {
        items.add(item);
        System.out.println("Pushed: " + item);
    }

    public T pop() {
        if (isEmpty()) {
            System.out.println("Stack Underflow: Cannot pop from an empty stack.");
            return null;
        }
        return items.remove(items.size() - 1);
    }

    public T peek() {
        if (isEmpty()) {
            System.out.println("Stack is empty.");
            return null;
        }
        return items.get(items.size() - 1);
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }
}

public class CS5P4 {
    public static void main(String[] args) {
        Stack<Integer> intStack = new Stack<>();
        intStack.push(10);
        intStack.push(20);
        intStack.push(30);
        System.out.println("Top Integer: " + intStack.peek());
        System.out.println("Popped Integer: " + intStack.pop());
        System.out.println("Popped Integer: " + intStack.pop());
        System.out.println("Popped Integer: " + intStack.pop());
        intStack.pop();

        System.out.println();

        Stack<String> strStack = new Stack<>();
        strStack.push("First");
        strStack.push("Second");
        System.out.println("Top String: " + strStack.peek());
        System.out.println("Popped String: " + strStack.pop());
        System.out.println("Is String Stack Empty? " + strStack.isEmpty());
    }
}
