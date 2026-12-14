class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer>set = new HashSet<>();
        for(int i=0;i<nums.length;i++){
            set.add(nums[i]);
        }

        int max = 0;
        for(int num:set){
            int curr = num;
            int count = 1;

            if(!set.contains(curr-1)){

                while(set.contains(curr+1)){
                    curr++;
                    count++;
                }
            }
            max = Math.max(max,count);
        }
        return max;
    }
}