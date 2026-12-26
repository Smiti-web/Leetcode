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
    public ListNode deleteDuplicates(ListNode head) {
         if(head==null){return head;}
        ListNode temp=head;
        ListNode prev=temp.next;
        if(head==null){return head;}
        while(temp.next!=null){
            if(temp.val==prev.val){
               temp.next=temp.next.next;
            prev=temp.next;
            }
            else{
                temp=temp.next;
                prev=temp.next;
            }

            }

        return head;
    }
}