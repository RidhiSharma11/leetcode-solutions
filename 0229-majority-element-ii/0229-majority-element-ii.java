class Solution {
    public List<Integer> majorityElement(int[] nums) {
        List<Integer>list = new ArrayList<>();
        int freq1=0,ans1=0;
        int freq2=0,ans2=0;

        for(int i=0;i<nums.length;i++){
            if(ans1==nums[i] && freq1>0){
                freq1++;
            }

            else if(ans2==nums[i] && freq2>0){
                freq2++;
            }

            else if(freq1==0){
                ans1=nums[i];
                freq1=1;
            }

            else if(freq2==0){
                ans2=nums[i];
                freq2=1;
            }

            else{
                freq1--;
                freq2--;
            }
        }

        freq1=0;
        freq2=0;

        for(int num:nums){
            if(num==ans1){
                freq1++;
            }

            else if(num==ans2){
                freq2++;
            }
        }

        if(freq1>nums.length/3){
            list.add(ans1);
        }

        if(freq2>nums.length/3){
            list.add(ans2);
        }
        return list;
    }
}