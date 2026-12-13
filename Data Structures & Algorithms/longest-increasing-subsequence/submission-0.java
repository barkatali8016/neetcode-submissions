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
        int[][] dp=new int[nums.length+1][nums.length+1];
        for(int i=0;i<nums.length;i++){
            Arrays.fill(dp[i],-1);
        }
        return getCount(0,nums,-1,dp);
    }
}
