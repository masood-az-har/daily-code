class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int[][] dp = new int[n][3];

        // Base cases
        dp[0][0] = -prices[0];        // HOLD
        dp[0][1] = Integer.MIN_VALUE; // SOLD
        dp[0][2] = 0;                // REST

        for (int i = 1; i < n; i++) {

            // HOLD: Continue holding or buy today
            dp[i][0] = Math.max(dp[i-1][0],
                               dp[i-1][2] - prices[i]);

            // SOLD: Sell previously held stock
            dp[i][1] = dp[i-1][0] + prices[i];

            // REST: Continue resting or cooldown
            dp[i][2] = Math.max(dp[i-1][2], dp[i-1][1]);
        }

        return Math.max(dp[n-1][1], dp[n-1][2]);
    }
}