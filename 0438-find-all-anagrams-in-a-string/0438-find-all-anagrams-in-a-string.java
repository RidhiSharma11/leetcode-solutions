class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        HashMap<Character,Integer>map=new HashMap<>();
        HashMap<Character,Integer>pmap = new HashMap<>();
        List<Integer>ans=new ArrayList<>();

        if(s.length()<p.length()){
            return ans;
        }

        for(int j=0;j<p.length();j++){
            pmap.put(p.charAt(j),pmap.getOrDefault(p.charAt(j),0)+1);
        }

        int i=0;

        for(int j=0;j<s.length();j++){
            map.put(s.charAt(j),map.getOrDefault(s.charAt(j),0)+1);

            if((j-i+1)>p.length()){
                map.put(s.charAt(i),map.get(s.charAt(i))-1);

                if(map.get(s.charAt(i))==0){
                    map.remove(s.charAt(i));
                }
                i++;
            }

            if(map.equals(pmap)){
                ans.add(i);
            }
        }
        return ans;
    }
}