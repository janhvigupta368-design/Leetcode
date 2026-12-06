class Solution {
    public int majorityElement(int[] nums) {
        Map<Integer,Integer> ans=new HashMap<>();
        int n=nums.length;
        int t=n/2;
        for(int num:nums){
            int k=ans.getOrDefault(num,0)+1;
            if(k>t){
                return num;
            }
            ans.put(num,k);
        }
     return -1;   
    }
}