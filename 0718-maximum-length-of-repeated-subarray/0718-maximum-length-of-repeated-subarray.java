class Solution {
     int max=0;
    public int findLength(int[] arr, int[] brr) {
        int I=arr.length;
        int J=brr.length;
       
        int dp[][]=new int[I][J];
        for(int r[]:dp){
            Arrays.fill(r,-1);
        }
        for(int i=1;i<=I;i++ ){
            for(int j=1;j<=J;j++){
                 solve(i-1,arr,j-1,brr,dp);
            }
        }
       
        return max;

        
    }
     public int solve(int i,int arr[],int j,int brr[],int dp[][]){
        if(i<0||j<0){
            return 0;
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        if(arr[i]==brr[j]){
             dp[i][j]=1+solve(i-1,arr,j-1,brr,dp);
             if(dp[i][j]>max){
                max=dp[i][j];
             }
        }else{      
         dp[i][j]=0;}
         return dp[i][j];
     
    }
}