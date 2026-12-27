
import java.util.Stack;

public class LC155MinStack {

    Stack<Integer> stack = new Stack<>();
    Stack<int[]> minStack = new Stack<>();

    public LC155MinStack() {

    }

    public void push(int value) {

        stack.push(value);

        if (minStack.isEmpty() || value < minStack.peek()[0]) {
            minStack.push(new int[]{value, 1});
        }
        else if (value == minStack.peek()[0]) {
            minStack.peek()[1]++;
        }
    }

    public void pop() {

        int value = stack.pop();

        if (value == minStack.peek()[0]) {

            minStack.peek()[1]--;

            if (minStack.peek()[1] == 0) {
                minStack.pop();
            }
        }
    }

    public int top() {
        return stack.peek();
    }

    public int getMin() {
        return minStack.peek()[0];
    }

    public static void main(String[] args) {

        LC155MinStack minStack = new LC155MinStack();

        minStack.push(5);
        minStack.push(3);
        minStack.push(3);
        minStack.push(7);
        minStack.push(2);

        System.out.println("Minimum: " + minStack.getMin());

        minStack.pop();
        System.out.println("Minimum: " + minStack.getMin());

        minStack.pop();
        System.out.println("Minimum: " + minStack.getMin());

        minStack.pop();
        System.out.println("Minimum: " + minStack.getMin());
    }
}
