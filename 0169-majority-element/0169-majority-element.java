class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int x:nums){
            map.put(x,map.getOrDefault(x,0)+1);
        }
        int max = 0;
        int ans = 0;
        for(int val:map.keySet()){
            if(map.get(val)>max){
                max=map.get(val);
                ans = val;
            }
        }   
        return ans;
    }
}