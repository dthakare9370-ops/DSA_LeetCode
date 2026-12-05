
class Solution {
    public ListNode rotateRight(ListNode head, int k) {

        // Step 1: Handle edge cases
        if (head == null || head.next == null || k == 0) {
            return head;
        }

        // Step 2: Find length and tail
        int len = 1;
        ListNode tail = head;

        while (tail.next != null) {
            tail = tail.next;
            len++;
        }

        // Step 3: Optimize rotation
        k = k % len;

        if (k == 0) {
            return head;
        }

        // Step 4: Make linked list circular
        tail.next = head;

        // Step 5: Find new tail
        int steps = len - k;
        ListNode newTail = head;

        for (int i = 1; i < steps; i++) {
            newTail = newTail.next;
        }

        // Step 6: Find new head
        ListNode newHead = newTail.next;

        // Step 7: Break circular linked list
        newTail.next = null;

        return newHead;
    }
}
