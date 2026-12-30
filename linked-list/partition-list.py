# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class Solution:
    def partition(self, head: Optional[ListNode], x: int) -> Optional[ListNode]:
        before_head=ListNode(0)
        after_node=ListNode(0)
        before=before_head
        after=after_node

        while head!=None:
            if head.val<x:
                before.next=head
                before=before.next
            else:
                after.next=head
                after=after.next
            head=head.next
        before.next = after_node.next  # Join the two lists
        after.next = None              # End the list properly
        return before_head.next        # Final head of new list

        
        
