class Solution {
    static void solve(int[] nums,int n,List<List<Integer>> ans,List<Integer> curr ){
        if(curr.size()==n){
            ans.add(new ArrayList<>(curr));
            return;
        }
        for(int i=0;i<n;i++){
            if(curr.contains(nums[i])){
                continue;
            }
                curr.add(nums[i]);
                solve(nums,n,ans,curr);
                curr.remove(curr.size()-1);
            
        }
    }
    public List<List<Integer>> permute(int[] nums) {
        int n=nums.length;
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> curr=new ArrayList<>();
        solve(nums,n,ans,curr);
        return ans;
    }
}