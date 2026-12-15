class Solution {
    public int numSquares(int n) {
        int a=(int)Math.sqrt(n);
        int arr[]=new int[a];
        for(int i=0;i<a;i++){
            arr[i]=(i+1)*(i+1);
        }
        int dp[][]=new int[a][n+1];
        for(int row[]:dp){
            Arrays.fill(row,-1);
        }
        return solve(a-1,arr,n,dp);
        
    }
    public int solve(int i,int arr[],int t,int dp[][]){
        if(i==0){
            return t;
        }
        if(dp[i][t]!=-1){
            return dp[i][t];
        }
        int notpick=solve(i-1,arr,t,dp);
        int pick=Integer.MAX_VALUE;
        if(arr[i]<=t){
            pick=1+solve(i,arr,t-arr[i],dp);
        }
        return dp[i][t]=Math.min(pick,notpick);
    }
}