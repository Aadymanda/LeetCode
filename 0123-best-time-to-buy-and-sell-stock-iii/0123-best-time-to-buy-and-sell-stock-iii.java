import java.util.Arrays;

class Solution {
    public int maxProfit(int[] arr) {
        int n = arr.length;
        int cap = 2;
        int[][][] dp = new int[n][2][cap + 1];
        for (int i = 0; i < n; i++) {
            for (int b = 0; b < 2; b++) {
                Arrays.fill(dp[i][b], -1);
            }
        }
        return solve(0, arr, dp, 1, cap);
    }

    public int solve(int i, int[] arr, int[][][] dp, int buy, int cap) {
        int n = arr.length;
        if (i == n || cap == 0) {
            return 0;
        }
        if (dp[i][buy][cap] != -1) {
            return dp[i][buy][cap];
        }

        int profit;
        if (buy == 1) {
            profit = Math.max(
                -arr[i] + solve(i + 1, arr, dp, 0, cap),
                solve(i + 1, arr, dp, 1, cap)
            );
        } else {
            profit = Math.max(
                arr[i] + solve(i + 1, arr, dp, 1, cap - 1),
                solve(i + 1, arr, dp, 0, cap)
            );
        }

        return dp[i][buy][cap] = profit;
    }
}