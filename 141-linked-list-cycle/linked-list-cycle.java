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
    public boolean hasCycle(ListNode head) {
        ListNode temp=head;
        ListNode prev=head;
        while(prev!=null && prev.next!=null){
            temp=temp.next;
            prev=prev.next.next;
            if(prev==temp){
                return true;
            }
            
        }
        return false;
    }
}