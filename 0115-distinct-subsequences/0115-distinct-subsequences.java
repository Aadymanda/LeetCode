class Solution {
    public int numDistinct(String s, String t) {
        int i=s.length();
        int j=t.length();
        int dp[][]=new int[i][j];
        for(int r[]:dp){
            Arrays.fill(r,-1);
        }
        return solve(i-1,s,j-1,t,dp);
        
    }
    public int solve(int i,String s,int j,String t,int dp[][]){
        if(j<0){
            return 1;
        }
        if(i<0){
            return 0;
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        if(s.charAt(i)==t.charAt(j)){
            return dp[i][j]=solve(i-1,s,j-1,t,dp)+solve(i-1,s,j,t,dp);
        }
        return dp[i][j]=solve(i-1,s,j,t,dp);
    }
}