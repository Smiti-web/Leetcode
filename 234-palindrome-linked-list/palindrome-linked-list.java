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
    public ListNode copyLL(ListNode head){
        ListNode newHead= new ListNode(0);
        ListNode copy=newHead;
        while(head!=null){
            copy.next=new ListNode(head.val);
            copy=copy.next;
            head=head.next;
        }
        return newHead.next;
    }

    public ListNode reverse(ListNode temp){
        if(temp==null || temp.next==null){
            return temp;
        }
        ListNode ans=reverse(temp.next);
        temp.next.next=temp;
        temp.next=null;
        return ans;
}  

    public boolean isPalindrome(ListNode head) {
        ListNode prev=copyLL(head);
        ListNode t=reverse(prev);
        ListNode temp=head;
        while(temp!=null && t!=null){
        if(t.val!=temp.val){
            return false;
        }
        temp=temp.next;
        t=t.next;

        }
        return true;



    }
}