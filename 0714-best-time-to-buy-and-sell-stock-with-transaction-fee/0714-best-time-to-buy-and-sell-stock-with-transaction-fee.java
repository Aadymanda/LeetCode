class Solution {
    public int maxProfit(int[] arr,int fee) {
        int n = arr.length;
       
        int[][] dp = new int[n][2];
        for (int i = 0; i < n; i++) {
           Arrays.fill(dp[i],-1);
        }
        return solve(0, arr, dp, 1,fee);
    }

    public int solve(int i, int[] arr, int[][] dp, int buy,int fee) {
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
                -arr[i] + solve(i + 1, arr, dp, 0,fee),
                solve(i + 1, arr, dp, 1,fee)
            );
        } else {
            profit = Math.max(
                arr[i]-fee + solve(i + 1, arr, dp, 1,fee),
                solve(i + 1, arr, dp, 0,fee)
            );
        }

        return dp[i][buy] = profit;
    }
}