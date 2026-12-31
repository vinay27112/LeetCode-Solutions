class Solution {
    public int helper(int[] coins, int amount, int i, int[][] dp) {
        if (amount == 0)
            return 0;
        if (amount < 0 || i == coins.length)
            return Integer.MAX_VALUE / 2;
        if (dp[i][amount] != -1)
            return dp[i][amount];
        int take = 1 + helper(coins, amount - coins[i], i, dp);
        int skip = helper(coins, amount, i + 1, dp);
        return dp[i][amount] = Math.min(take, skip);
    }

    public int coinChange(int[] coins, int amount) {
        int[][] dp = new int[coins.length][amount+1];
        for(int i = 0; i < dp.length; i++)
            for(int j = 0; j < dp[0].length; j++) dp[i][j] = -1;
        int ans = helper(coins, amount, 0, dp);
        return ans >= Integer.MAX_VALUE / 2 ? -1 : ans;
    }
}