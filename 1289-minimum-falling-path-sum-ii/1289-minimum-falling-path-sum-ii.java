class Solution {
    public int minFallingPathSum(int[][] arr) {
        int m = arr.length;
        if(m==1){return arr[0][0];}
        int min = arr[0][0];
        int dp[][] = new int[m][m];
        int smin = Integer.MAX_VALUE;
        int minI = 0;
        for (int j = 1; j < m; j++) {
            if (arr[0][j] <= min) {
                smin = min;
                min = arr[0][j];
                minI = j;
            } else if (arr[0][j] < smin) {
                smin = arr[0][j];
            }
        }
        for (int i = 1; i < m; i++) {
            for (int j = 0; j < m; j++) {
                if (j == minI) {
                    dp[i][j] = arr[i][j] + smin;
                } else {
                    dp[i][j] = arr[i][j] + min;
                }

            }
            min = dp[i][0];
            smin = Integer.MAX_VALUE;
            minI = 0;
            for (int j = 1; j < m; j++) {
                if (dp[i][j] <= min) {
                    smin = min;
                    min = dp[i][j];
                    minI = j;
                } else if (dp[i][j] < smin) {
                    smin = dp[i][j];
                }
            }
        }
        int ans = Integer.MAX_VALUE;
        for (int j = 0; j < m; j++) {
            ans = Math.min(ans, dp[m - 1][j]);
        }
        return ans;

    }
}