
import java.util.LinkedList;
import java.util.Queue;

public class LC225ImplementStackUsingQueues {

    Queue<Integer> q1 = new LinkedList<>();
    Queue<Integer> q2 = new LinkedList<>();

    public LC225ImplementStackUsingQueues() {

    }

    public void push(int x) {


        //  q.offer(x);

        // int size = q.size();

        // for (int i = 0; i < size - 1; i++) {
        //     q.offer(q.poll());
        // }

        // Step 1: Insert new element into q1
        q1.offer(x);

        // Step 2: Transfer old elements from q2 to q1
        while (!q2.isEmpty()) {
            q1.offer(q2.poll());
        }

        // Step 3: Swap q1 and q2 references
        Queue<Integer> temp = q1;
        q1 = q2;
        q2 = temp;
    }

    public int pop() {
        return q2.poll();
    }

    public int top() {
        return q2.peek();
    }

    public boolean empty() {
        return q2.isEmpty();
    }

    public static void main(String[] args) {

        LC225ImplementStackUsingQueues st =
                new LC225ImplementStackUsingQueues();

        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        st.push(50);

        System.out.println("Top: " + st.top());

        System.out.println("Pop: " + st.pop());
        System.out.println("Pop: " + st.pop());

        System.out.println("Top: " + st.top());

        System.out.println("Is Empty: " + st.empty());
    }
}
