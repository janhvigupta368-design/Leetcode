/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        if(headA==null&& headB==null){
            return null;
        }
        ListNode a=headA;
        ListNode b=headB;
        while(a!=null& b!=null){
            a=a.next;
            b=b.next;
        }
        if(a==null){
            int bExtLen=0;
            while(b!=null){
                b=b.next;
                bExtLen++;
            }
            while(bExtLen>0){
               headB=headB.next; 
               bExtLen--;
            }
        }
        else{
             int aExtLen=0;
             while(a!=null){
                a=a.next;
                aExtLen++;
             }
             while(aExtLen>0){
                headA=headA.next; 
                aExtLen--;
             }
        }
        while(headA!=null && headB!=null){
            if(headA==headB){
                return headA;
            }
            else{
                headA=headA.next;
                headB=headB.next;
            }
        }
        return null;
        
    }
}