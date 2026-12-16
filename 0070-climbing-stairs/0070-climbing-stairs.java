class Solution {
    public int nofWays(int n,int[] dp){
        if(n==0 || n==1){
            return 1;
        }
           if(dp[n]!=-1){
            return dp[n];
          }
         return dp[n] = nofWays(n-2,dp)+ nofWays(n-1,dp);

    }
    public int climbStairs(int n) {
        int[] dp = new int[n+1];
         Arrays.fill(dp,-1);
        return nofWays(n,dp);
    }
}