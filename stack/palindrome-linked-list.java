/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public boolean isPalindrome(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;

        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        ListNode secondHalf = ReverseLL(slow.next);
        slow.next = null;
        ListNode first = head;
        ListNode second = secondHalf;

        while (second != null) {
            if (first.val != second.val) {
                ReverseLL(secondHalf);
                return false;
            }
            first = first.next;
            second = second.next;

        }

        ReverseLL(secondHalf);
        return true;

    }

    public static ListNode ReverseLL(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;
        ListNode next = null;

        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
    }
}