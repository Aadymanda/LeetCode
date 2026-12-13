class Solution {
    public int minPathSum(int[][] arr) {
        int m=arr.length;
        int n=arr[0].length;
        int dp[][]=new int [m][n];
        dp[0][0]=arr[0][0];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(i==0&&j==0)continue;
                int up=Integer.MAX_VALUE;
                int left=Integer.MAX_VALUE;
                if(i>0)up=dp[i-1][j];
                if(j>0)left=dp[i][j-1];
                dp[i][j]=arr[i][j]+Math.min(up,left);

            }
        }
        return dp[m-1][n-1];
        
    }
}