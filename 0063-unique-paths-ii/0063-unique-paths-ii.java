class Solution {
    public int uniquePathsWithObstacles(int[][] o) {
        
        int m=o.length;
        int n=o[0].length;
        if(o[0][0]==1||o[m-1][n-1]==1)return 0;
         int dp[][]=new int[m][n];
        dp[0][0]=1;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(i==0&&j==0)continue;
                int up=0;
                int left=0;
                if(o[i][j]==1){dp[i][j]=0;
                continue;}
                if(i>0)up=dp[i-1][j];
                if(j>0)left=dp[i][j-1];
               
                dp[i][j]=up+left;

            }
        }
        return dp[m-1][n-1];

        
    
        
    }
}