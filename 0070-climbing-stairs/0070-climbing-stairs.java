class Solution {
    private int[] dp;
    public int climbStairs(int n) {
        if(dp==null)dp=new int[n+1];
        if(n==0)return 1;
        if(n==1)return 1;
        if(dp[n]!=0){
            return dp[n];
        }
        return dp[n]=climbStairs(n-1)+climbStairs(n-2);
        
    }
}