import java.util.Arrays;

class Solution {
    private static final int INF = (int) 1e9;

    public int coinChange(int[] arr, int amount) {
        int n = arr.length;
        if (amount == 0) {
            return 0;
        }
        if (amount < 0) {
            return -1;
        }

        int[][] dp = new int[n][amount + 1];
        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        int ans = solve(n - 1, arr, amount, dp);
        return ans >= INF ? -1 : ans;
    }

    public int solve(int idx, int[] arr, int amount, int[][] dp) {
        if (idx == 0) {
            if (arr[0] > 0 && amount % arr[0] == 0) {
                return amount / arr[0];
            }
            return INF;
        }

        if (dp[idx][amount] != -1) {
            return dp[idx][amount];
        }

        int notPick = solve(idx - 1, arr, amount, dp);

        int pick = INF;
        if (arr[idx] > 0 && arr[idx] <= amount) {
            pick = 1 + solve(idx, arr, amount - arr[idx], dp);
        }

        return dp[idx][amount] = Math.min(pick, notPick);
    }
}