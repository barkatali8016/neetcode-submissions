class Solution {
    int getCount(int i,int[] nums,int prevIndex,int [][] dp){
        if(i==nums.length){
            return 0;
        }
        int column=prevIndex+1;
        if(dp[i][column]!=-1)
            return dp[i][column];
       int best=getCount(i+1,nums,prevIndex,dp);
       if(prevIndex ==-1 || nums[prevIndex]<nums[i]){
            int pick=1+getCount(i+1,nums,i,dp);
            best=Math.max(best,pick);
       }
       return dp[i][column]=best;
    }
    public int lengthOfLIS(int[] nums) {
    int n = nums.length;
    int[][] dp = new int[n + 1][n + 1];

    for (int i = n - 1; i >= 0; i--) {
        for (int prevIndex = i - 1; prevIndex >= -1; prevIndex--) {
            int best = dp[i + 1][prevIndex + 1]; // Skip nums[i]

            if (prevIndex == -1 || nums[prevIndex] < nums[i]) {
                int take = 1 + dp[i + 1][i + 1]; // Pick nums[i]
                best = Math.max(best, take);
            }

            dp[i][prevIndex + 1] = best;
        }
    }

    return dp[0][0];
}
}
