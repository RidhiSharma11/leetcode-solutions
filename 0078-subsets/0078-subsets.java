class Solution {
    public List<List<Integer>> subsets(int[] nums) {
       List<List<Integer>> ans = new ArrayList<>();
       List<Integer>list = new ArrayList<>();
       findSubsets(nums,ans,list,0);
       return ans;
    }
    public void findSubsets(int[] nums,List<List<Integer>> ans,List<Integer>list,int index){
        if(index==nums.length){
            ans.add(new ArrayList(list));
            return;
        }
            findSubsets(nums,ans,list,index+1);
            list.add(nums[index]);
            findSubsets(nums,ans,list,index+1);
            list.remove(list.size()-1);
    }
}