// implementing stack using 2 queues
import java.util.*;

public class stackUsingTwoQueue {
    static class Stack {
        Queue<Integer> q1 = new LinkedList<>();
        Queue<Integer> q2 = new LinkedList<>();

        // is empty
        public boolean isEmpty() {
            return q1.isEmpty() && q2.isEmpty();
        }

        // push
        public void push(int data) {
            // adding to non-empty queue
            if (!q1.isEmpty()) {
                q1.add(data);
            } else {
                q2.add(data);
            }
        }

        // pop
        public int pop() {
            if (isEmpty()) {
                return -1;
            }
            int top = -1;
            // case 1 for checking in q1
            if (!q1.isEmpty()) {
                while (!q1.isEmpty()) {
                    top = q1.remove();
                    if (q1.isEmpty()) {
                        break;
                    }
                    q2.add(top);
                }
            } else {
                // case 2 when q2 is non-empty
                while (!q2.isEmpty()) {
                    top = q2.remove();
                    if (q2.isEmpty()) {
                        break;
                    }
                    q1.add(top);
                }
            }
            return top;
        }

        // peek
        public int peek() {
            if (isEmpty()) {
                return -1;
            }
            int top = -1;
            // case 1 for checking in q1
            if (!q1.isEmpty()) {
                while (!q1.isEmpty()) {
                    top = q1.remove();
                    q2.add(top);
                }
            } else {
                // case 2 when q2 is non-empty
                while (!q2.isEmpty()) {
                    top = q2.remove();
                    q1.add(top);
                }
            }
            return top;
        }
    }

    public static void main(String args[]) {
        Stack s = new Stack();
        s.push(1);
        s.push(2);
        s.push(3);
        while (!s.isEmpty()) {
            System.out.print(s.pop() + " "); //3 2 1
        }
    }
}
