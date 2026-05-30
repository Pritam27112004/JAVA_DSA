import java.util.Stack;

public class stackUsingJCF {
    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();

        // Example usage
        stack.push(10);
        stack.push(20);
        stack.push(30);

        while(!stack.isEmpty()) {
            System.out.println("Top element: " + stack.peek()); // Prints the top element // 30 20 10
            stack.pop(); // Removes the top element
        }
    }
}