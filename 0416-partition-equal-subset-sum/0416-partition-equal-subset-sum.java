class Solution {
    public boolean canPartition(int[] arr) {
        int sum=0;
        for(int i:arr){
            sum+=i;
        }
        if(sum%2==1)return false;
        int n=arr.length;
        int t=sum/2;
        boolean dp[][]=new boolean[n][t+1];
        dp[0][0]=true;
        if(arr[0]<=t){
           dp[0][arr[0]]=true;
        }
        for(int i=1;i<n;i++){
            dp[i][0]=true;
            for(int j=1;j<=t;j++){
                boolean skip=dp[i-1][j];
                boolean take=false;
                if(arr[i]<=j){
                    take=dp[i-1][j-arr[i]];
                }
                dp[i][j]=take||skip;
            }
        }
        return dp[n-1][t];
        
    }
}