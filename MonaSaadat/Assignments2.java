import java.util.Stack;
import java.util.Queue;
import java.util.LinkedList;
import java.util.PriorityQueue;

public class Assignments2 {

    // Q1: Reverse a String using Stack.
    public static String reverseString(String text) {
        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < text.length(); i++) {
            stack.push(text.charAt(i));
        }

        String result = "";

        while (!stack.isEmpty()) {
            result += stack.pop();
        }

        return result;
    }

    // Q2: Sort a Stack using another Stack.
    public static Stack<Integer> sortStack(Stack<Integer> stack) {
        Stack<Integer> temp = new Stack<>();

        while (!stack.isEmpty()) {
            int value = stack.pop();

            while (!temp.isEmpty() && temp.peek() < value) {
                stack.push(temp.pop());
            }

            temp.push(value);
        }

        return temp;
    }

    // Q3: Reverse a Queue using Stack.
    public static Queue<Integer> reverseQueue(Queue<Integer> queue) {
        Stack<Integer> stack = new Stack<>();

        while (!queue.isEmpty()) {
            stack.push(queue.remove());
        }

        while (!stack.isEmpty()) {
            queue.add(stack.pop());
        }

        return queue;
    }

    // Q4: Create a Priority Queue that removes the smallest element first.
    public static PriorityQueue<Integer> createPriorityQueue() {
        return new PriorityQueue<>();
    }

    // Q5: Merge two sorted Queues into one sorted Queue.
    public static Queue<Integer> mergeQueues(
            Queue<Integer> queue1, Queue<Integer> queue2) {

        Queue<Integer> result = new LinkedList<>();

        while (!queue1.isEmpty() && !queue2.isEmpty()) {
            if (queue1.peek() <= queue2.peek()) {
                result.add(queue1.remove());
            } else {
                result.add(queue2.remove());
            }
        }

        while (!queue1.isEmpty()) {
            result.add(queue1.remove());
        }

        while (!queue2.isEmpty()) {
            result.add(queue2.remove());
        }

        return result;
    }

}

// Student: منى محمد سعادات