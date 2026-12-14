class Solution {
    public int arrangeCoins(int n) {
        long coins = n;
        long i = 1;
        while ((i * (i + 1)) / 2 <= coins) {
            i++;
        }
        return (int) (i - 1);
    }
}