class Solution {
    public int maxProfit(int[] arr) {
        int n = arr.length;
       
        int[][] dp = new int[n][2];
        for (int i = 0; i < n; i++) {
           Arrays.fill(dp[i],-1);
        }
        return solve(0, arr, dp, 1);
    }

    public int solve(int i, int[] arr, int[][] dp, int buy) {
        int n = arr.length;
        if (i >= n) {
            return 0;
        }
        if (dp[i][buy]!= -1) {
            return dp[i][buy];
        }

        int profit;
        if (buy == 1) {
            profit = Math.max(
                -arr[i] + solve(i + 1, arr, dp, 0),
                solve(i + 1, arr, dp, 1)
            );
        } else {
            profit = Math.max(
                arr[i] + solve(i + 2, arr, dp, 1),
                solve(i + 1, arr, dp, 0)
            );
        }

        return dp[i][buy] = profit;
    }
}