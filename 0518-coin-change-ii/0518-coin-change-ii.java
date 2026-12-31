class Solution {
    public int helper(int amount, int[] coins, int i, Integer[][] dp) {
        if(i >= coins.length || amount < 0) return 0;
        if(amount == 0) return 1;
        if(dp[amount][i] != null) return dp[amount][i];
        int same = helper(amount - coins[i], coins, i, dp);
        int change = helper(amount, coins, i+1, dp);
        return dp[amount][i] = same + change;
    }
    public int change(int amount, int[] coins) {
        Integer[][] dp = new Integer[amount + 1][coins.length];
        return helper(amount, coins, 0, dp);
    }
}