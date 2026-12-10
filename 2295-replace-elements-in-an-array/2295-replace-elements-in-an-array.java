class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n=nums.length;int m=operations.length;
        Map<Integer,Integer> ans=new HashMap<>();
        for(int i=0;i<n;i++){
            ans.put(nums[i],i);
        }
        for(int[] op:operations){
            int index=ans.remove(op[0]);
            nums[index]=op[1];
            ans.put(op[1],index);
        }
        return nums;
    }
}