
import java.util.Stack;

public class LC232ImplementQueueUsingStacks {

    Stack<Integer> s1 = new Stack<>();
    Stack<Integer> s2 = new Stack<>();

    // Push element into Queue
    public void push(int x) {
        s1.push(x);
    }

    // Remove front element
    public int pop() {

        if (s2.isEmpty()) {
            while (!s1.isEmpty()) {
                s2.push(s1.pop());
            }
        }

        return s2.pop();
    }

    // Get front element
    public int peek() {

        if (s2.isEmpty()) {
            while (!s1.isEmpty()) {
                s2.push(s1.pop());
            }
        }

        return s2.peek();
    }

    // Check whether Queue is empty
    public boolean empty() {
        return s1.isEmpty() && s2.isEmpty();
    }

    public static void main(String[] args) {

        LC232ImplementQueueUsingStacks q =
                new LC232ImplementQueueUsingStacks();

        q.push(10);
        q.push(20);
        q.push(30);

        System.out.println("Front: " + q.peek());

        System.out.println("Pop: " + q.pop());
        System.out.println("Pop: " + q.pop());

        q.push(40);

        System.out.println("Front: " + q.peek());

        System.out.println("Pop: " + q.pop());
        System.out.println("Pop: " + q.pop());

        System.out.println("Is Empty: " + q.empty());
    }
}
