import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;

public class Assignments1 {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    static class DNode {
        int data;
        DNode next;
        DNode prev;

        DNode(int data) {
            this.data = data;
        }
    }

    static class CNode {
        int data;
        CNode next;

        CNode(int data) {
            this.data = data;
        }
    }

    // Question 2: Remove a random element from an array.
    public static int[] removeRandomElement(int[] arr) {
        if (arr == null || arr.length == 0) {
            return arr;
        }

        int index = ThreadLocalRandom.current().nextInt(arr.length);
        int[] result = new int[arr.length - 1];

        for (int i = 0, j = 0; i < arr.length; i++) {
            if (i != index) {
                result[j++] = arr[i];
            }
        }

        return result;
    }

    // Question 4: Reverse an array in place.
    public static void reverseArray(int[] arr) {
        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
    }

    // Question 6: Rotate a singly linked list to the right by k positions.
    public static Node rotateRight(Node head, int k) {
        if (head == null || head.next == null || k <= 0) {
            return head;
        }

        int length = 1;
        Node tail = head;

        while (tail.next != null) {
            tail = tail.next;
            length++;
        }

        k = k % length;

        if (k == 0) {
            return head;
        }

        tail.next = head;

        int steps = length - k;
        Node newTail = tail;

        while (steps-- > 0) {
            newTail = newTail.next;
        }

        Node newHead = newTail.next;
        newTail.next = null;

        return newHead;
    }

    // Question 8: Search for a value in a singly linked list.
    public static int searchSinglyList(Node head, int value) {
        int index = 0;

        while (head != null) {
            if (head.data == value) {
                return index;
            }

            head = head.next;
            index++;
        }

        return -1;
    }

    // Question 10: Remove duplicate values from a doubly linked list.
    public static DNode removeDuplicates(DNode head) {
        Set<Integer> seen = new HashSet<>();
        DNode current = head;

        while (current != null) {
            if (seen.contains(current.data)) {
                DNode nextNode = current.next;

                if (current.prev != null) {
                    current.prev.next = current.next;
                } else {
                    head = current.next;
                }

                if (current.next != null) {
                    current.next.prev = current.prev;
                }

                current = nextNode;
            } else {
                seen.add(current.data);
                current = current.next;
            }
        }

        return head;
    }

    // Question 12: Search for a value in a doubly linked list.
    public static int searchDoublyList(DNode head, int value) {
        int index = 0;

        while (head != null) {
            if (head.data == value) {
                return index;
            }

            head = head.next;
            index++;
        }

        return -1;
    }

    // Question 14: Delete a node at a given position in a circular linked list.
    public static CNode deleteCircularNode(CNode head, int position) {
        if (head == null || position < 0) {
            return head;
        }

        if (position == 0) {
            if (head.next == head) {
                return null;
            }

            CNode last = head;

            while (last.next != head) {
                last = last.next;
            }

            head = head.next;
            last.next = head;

            return head;
        }

        CNode current = head;

        for (int i = 0; i < position - 1; i++) {
            current = current.next;

            if (current == head) {
                return head;
            }
        }

        if (current.next == head) {
            return head;
        }

        current.next = current.next.next;

        return head;
    }

    // Question 16: Split a circular linked list into two circular linked lists.
    public static CNode[] splitCircularList(CNode head) {
        CNode[] result = new CNode[2];

        if (head == null) {
            return result;
        }

        if (head.next == head) {
            result[0] = head;
            return result;
        }

        CNode slow = head;
        CNode fast = head;

        while (fast.next != head && fast.next.next != head) {
            slow = slow.next;
            fast = fast.next.next;
        }

        if (fast.next.next == head) {
            fast = fast.next;
        }

        result[0] = head;
        result[1] = slow.next;

        slow.next = result[0];
        fast.next = result[1];

        return result;
    }

}

// Student: منى محمد سعادات