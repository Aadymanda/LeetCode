class Solution {
    public int minFallingPathSum(int[][] arr) {
        int m=arr.length;
        int dp[][]=new int[m][m];
        for(int i=0;i<m;i++){
            dp[0][i]=arr[0][i];
        }
        for(int i=1;i<m;i++){
            for(int j=0;j<m;j++){
                int r=Integer.MAX_VALUE;
                int l=Integer.MAX_VALUE;
                int s=arr[i][j]+dp[i-1][j];
                if(j<m-1) r=arr[i][j]+dp[i-1][j+1];
                if(j>0) l=arr[i][j]+dp[i-1][j-1];
                dp[i][j]=Math.min(s,Math.min(r,l));

            }
        }
        int ans=Integer.MAX_VALUE;
        for(int i=0;i<m;i++){
            ans=Math.min(ans,dp[m-1][i]);

        }
        return ans;



        
    }
}