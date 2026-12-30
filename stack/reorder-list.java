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
    public ListNode findMiddle(ListNode head){
        ListNode fast = head;
        ListNode slow = head;
        while(fast != null && fast.next != null){
            fast = fast.next.next;
            slow = slow.next;
        }
        return slow;
    }

    public ListNode reverseList(ListNode head){
        ListNode curr = head;
        ListNode prev = null;
        while(curr != null){
            ListNode next = curr.next;

            curr.next = prev;
            prev = curr;
            curr = next;
        }

        return prev;
    }
    public void reorderList(ListNode head) {
        if(head == null || head.next == null){
            return;
        }
        if(head.next.next == null){
            return;
        }


       ListNode midd = findMiddle(head);
       ListNode l2 = reverseList(midd.next);
       midd.next = null;

       ListNode l1 = head;

       while(l1 != null && l2 != null){
        ListNode NN1 = l1.next;
        ListNode NN2 = l2.next;

        l1.next =l2;
        l2.next = NN1;

        l1 = NN1;
        l2 = NN2;
       }

    }
}