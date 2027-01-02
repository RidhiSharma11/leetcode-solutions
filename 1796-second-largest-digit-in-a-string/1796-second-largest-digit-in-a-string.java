class Solution {
    public int secondHighest(String s) {
        HashSet<Character>set = new HashSet<>();
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)>='0' && s.charAt(i)<='9'){
                set.add(s.charAt(i));
            }
        }
        int max = -1;
        int smax = -1;
        for(int x:set){
            if(max<x){
                smax=max;
                max=x;
            }
        }
        return smax==-1?-1:smax-'0';
    }
}