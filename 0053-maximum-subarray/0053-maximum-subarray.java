class Solution {
    public int maxSubArray(int[] nums) {
        int ps=0;
        int max=Integer.MIN_VALUE;
        for(int i=0;i<nums.length;i++){
            ps+=nums[i];
            max = Math.max(ps,max);
            if(ps<0){
                ps=0;
            }
        }
        return max;
    }
}