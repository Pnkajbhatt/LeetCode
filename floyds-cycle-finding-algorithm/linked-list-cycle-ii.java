/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode detectCycle(ListNode head) {
        ListNode newhead  = cyclePresent(head);
        if(newhead == null) return null;


        ListNode slow = head;
        ListNode fast = newhead;


        while(slow != fast){
            slow = slow.next;
            fast = fast.next;   
        }

        return slow;
    }
    public static ListNode cyclePresent(ListNode head){
        ListNode slow = head;
        ListNode fast = head;

        while(fast != null && fast.next != null){
            slow=slow.next;
            fast = fast.next.next;
            if(slow == fast){
                return slow ;
            }
        }
        return null;
    }
}