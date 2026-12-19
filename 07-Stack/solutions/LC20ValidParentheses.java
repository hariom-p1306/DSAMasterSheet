



import java.util.Stack;

public class LC20ValidParentheses {

    public static boolean isValid(String s) {

        Stack<Character> st = new Stack<>();

        for (char ch : s.toCharArray()) {

            // Opening brackets
            if (ch == '(' || ch == '{' || ch == '[') {
                st.push(ch);
            }

            // Closing brackets
            else {

                if (st.isEmpty()) {
                    return false;
                }

                if ((st.peek() == '(' && ch == ')') ||
                    (st.peek() == '{' && ch == '}') ||
                    (st.peek() == '[' && ch == ']')) {

                    st.pop();

                } else {
                    return false;
                }
            }
        }

        return st.isEmpty();
    }

    public static void main(String[] args) {

        String s = "({[]})";

        boolean result = isValid(s);

        System.out.println("Input: " + s);
        System.out.println("Output: " + result);
    }
}

