class Solution {
    public List<Integer> majorityElement(int[] nums) {
        List<Integer>list = new ArrayList<>();
        HashMap<Integer,Integer>map = new HashMap<>();
        for(int x:nums){
            map.put(x,map.getOrDefault(x,0)+1);
        }
        for(int val:map.keySet()){
            if(map.get(val)>nums.length/3){
              list.add(val);   
            }
        }

        return list;
    }
}