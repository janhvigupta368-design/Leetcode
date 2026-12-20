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
    public int[] nodesBetweenCriticalPoints(ListNode head) {
        List<Integer> ans=new ArrayList<>();
        if(head==null){
            return new int[]{-1,-1};
        }
        ListNode prev=head;
        ListNode curr=head.next;
        int i=1;
        while(curr!=null && curr.next!=null){
                if(curr.val>curr.next.val && curr.val>prev.val){
                    ans.add(i);
                }
                if(curr.val<prev.val&& curr.val<curr.next.val){
                    ans.add(i);
                }
                prev=prev.next;
                curr=curr.next;
                i++;
        }
        if(ans.size()<2){
               return new int[]{-1,-1};
        }
        int min_Distance=Integer.MAX_VALUE;
        for(int j=1;j<ans.size();j++){
            min_Distance=Math.min(min_Distance,ans.get(j)-ans.get(j-1));
        }
        int max_Distance=ans.get(ans.size()-1)-ans.get(0);
        return new int[]{min_Distance,max_Distance};

    }
}