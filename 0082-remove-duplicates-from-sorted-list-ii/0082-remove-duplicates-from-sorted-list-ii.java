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
       ListNode ans=new ListNode(-1);
       ListNode prev=ans;
       ListNode curr=head;
       while(curr!=null){
        if(curr.next!=null&&curr.val==curr.next.val){
            while(curr.next!=null&&curr.val==curr.next.val){
                curr=curr.next;
            }
            prev.next=curr.next;
        }
        else{
          prev.next=curr;
         prev=prev.next;
        }
        curr=curr.next;
       }
       ans=ans.next;
       return ans;

    }
}