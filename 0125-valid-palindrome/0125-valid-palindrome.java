class Solution {
    public boolean isPalindrome(String s) {
        String str = s.toLowerCase().trim();
        int i=0;
        int j=str.length()-1;

        while(i<j){
           if(Character.isLetterOrDigit(str.charAt(i))
           &&(Character.isLetterOrDigit(str.charAt(j)))){
            if(str.charAt(i)!=str.charAt(j)){
                return false;
            }
            i++;
            j--;
           }
           else{
            if(!Character.isLetterOrDigit(str.charAt(i))){
                i++;
            }
            else{
                j--;
            }
           }
        }
        return true;
    }
}