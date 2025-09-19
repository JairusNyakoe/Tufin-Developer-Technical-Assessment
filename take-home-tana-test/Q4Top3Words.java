public class Q5RotateList {

    static class ListNode {
        String val;
        ListNode next;

        ListNode(String val) {
            this.val = val;
        }
    }

    /**
     * Rotates a linked list to the right by k steps.
     */
    public static ListNode rotateRight(ListNode head, int k) {
        if (head == null || k == 0) return head;

        // Find length
        int length = 1;
        ListNode tail = head;
        while (tail.next != null) {
            length++;
            tail = tail.next;
        }

        // Make it circular
        tail.next = head;
        k = k % length;
        int stepsToNewHead = length - k;

        ListNode newTail = tail;
        while (stepsToNewHead-- > 0) {
            newTail = newTail.next;
        }

        ListNode newHead = newTail.next;
        newTail.next = null; // break circle
        return newHead;
    }

    // Helper to print linked list
    public static void printList(ListNode head) {
        while (head != null) {
            System.out.print(head.val + " -> ");
            head = head.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        ListNode head = new ListNode("ID_A01");
        head.next = new ListNode("ID_A02");
        head.next.next = new ListNode("ID_A03");
        head.next.next.next = new ListNode("ID_A04");
        head.next.next.next.next = new ListNode("ID_A05");
        head.next.next.next.next.next = new ListNode("ID_A06");

        ListNode rotated = rotateRight(head, 2);
        System.out.print("Result: ");
        printList(rotated);
        // Expected: ID_A05 -> ID_A06 -> ID_A01 -> ID_A02 -> ID_A03 -> ID_A04 -> null
    }
}
