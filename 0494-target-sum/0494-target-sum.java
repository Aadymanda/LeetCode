class Solution {
    public int findTargetSumWays(int[] arr, int target) {
        int n=arr.length;
        int ts=0;
        for(int i:arr){
            ts+=i;
        }
        if(Math.abs(target)>ts)return 0;
        if((ts-target)%2!=0){
            return 0;
        }
        int s=(ts-target)/2;
        int dp[][]=new int[n][s+1];
        dp[0][0]=1;
        if(arr[0]==0){
            dp[0][0]=2;
        }
        else if(arr[0]<=s){
            dp[0][arr[0]]=1;
        }
        for(int i=1;i<n;i++){
            for(int j=0;j<=s;j++){
                int skip=dp[i-1][j];
                int take=0;
                if(arr[i]<=j){
                    take=dp[i-1][j-arr[i]];
                }
                dp[i][j]=skip+take;
            }
        }
        return dp[n-1][s];
        
    }
}