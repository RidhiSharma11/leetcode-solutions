class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int sum = 0;
        int maxPoints = 0;
        for(int i=0;i<k;i++){
            sum+=cardPoints[i];
        }
        maxPoints = sum;
        
        int right = cardPoints.length-1;
        for(int i=k-1;i>=0;i--){
            sum-=cardPoints[i];
            sum+=cardPoints[right];

            right--;
            maxPoints = Math.max(sum,maxPoints);
        }
        return maxPoints;
    }
}