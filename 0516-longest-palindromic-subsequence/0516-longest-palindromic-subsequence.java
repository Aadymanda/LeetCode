class Solution {
    public int longestPalindromeSubseq(String s1) {
        String s2 = new StringBuilder(s1).reverse().toString();
        int i=s1.length();
        int j=s2.length();
        int dp[][]=new int[i][j];
        for(int r[]:dp){
            Arrays.fill(r,-1);
        }
        return solve(i-1,s1,j-1,s2,dp);
        
        
    }
     public int solve(int i,String s1,int j,String s2,int dp[][]){
        if(i<0||j<0){
            return 0;
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        if(s1.charAt(i)==s2.charAt(j)){
            return dp[i][j]=1+solve(i-1,s1,j-1,s2,dp);
        }
        return dp[i][j]=Math.max(solve(i-1,s1,j,s2,dp),solve(i,s1,j-1,s2,dp));
    }
}