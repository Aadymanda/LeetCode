class Solution {
    public int change(int amount, int[] arr) {
        int n=arr.length;
        int dp[][]=new int[n][amount+1];
        for(int row[]:dp){
            Arrays.fill(row,-1);
        }
        return solve(n-1,arr,amount,dp);
        
    }
    public int solve(int i,int arr[],int amount,int dp[][]){
        if(i==0){
            if(amount%arr[0]==0){
                return 1;
            }
            else{
                return 0;
            }
        }
        if(dp[i][amount]!=-1){
            return dp[i][amount];
        }
        int notpick=solve(i-1,arr,amount,dp);
        int pick=0;
        if(arr[i]<=amount){
            pick=solve(i,arr,amount-arr[i],dp);
        }
        return dp[i][amount]=pick+notpick;
    }
}