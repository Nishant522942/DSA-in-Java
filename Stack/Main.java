import java.util.ArrayDeque;
import java.util.Deque;

public class Main {
    static class ArrayStack {
        private final int[] data;
        private int top = -1;
        ArrayStack(int capacity) { data = new int[capacity]; }
        void push(int value) {
            if (top == data.length - 1) throw new IllegalStateException("Stack is full");
            data[++top] = value;
        }
        int pop() {
            if (top == -1) throw new IllegalStateException("Stack is empty");
            return data[top--];
        }
        int peek() {
            if (top == -1) throw new IllegalStateException("Stack is empty");
            return data[top];
        }
    }
    static boolean hasBalancedParentheses(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            if (c == '(' || c == '[' || c == '{') stack.push(c);
            else if (c == ')' || c == ']' || c == '}') {
                if (stack.isEmpty()) return false;
                char open = stack.pop();
                if ((c == ')' && open != '(') || (c == ']' && open != '[') ||
                    (c == '}' && open != '{')) return false;
            }
        }
        return stack.isEmpty();
    }
    public static void main(String[] args) {
        ArrayStack stack = new ArrayStack(5);
        stack.push(10); stack.push(20);
        System.out.println("Top: " + stack.peek());
        System.out.println("Popped: " + stack.pop());
        System.out.println("Balanced: " + hasBalancedParentheses("{[()]}"));
    }
}
