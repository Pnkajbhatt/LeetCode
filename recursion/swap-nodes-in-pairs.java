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
    public ListNode swapPairs(ListNode head) {
        ListNode d = new ListNode(-1);
        d.next = head;
        ListNode prev = d;
        SwapPairHelp(prev,head);
        return d.next;
    }
    public static void SwapPairHelp(ListNode prev,ListNode head){
        if(head == null || head.next == null){
            return;
        }
        ListNode f = head;
        ListNode s = head.next;

        f.next = s.next;
        s.next = f;
        prev.next = s;
        
        SwapPairHelp(f,f.next);
    }
}