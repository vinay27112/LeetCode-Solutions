class Solution {
    public int helper(int[] cost, int i, Integer[] dp){
        if(i >= cost.length) return 0;
        if(dp[i] != null) return dp[i];
        int oneStep = helper(cost, i + 1, dp);
        int twoStep = helper(cost, i + 2, dp);
        return dp[i] = cost[i] + Math.min(oneStep,twoStep);
    }
    public int minCostClimbingStairs(int[] cost) {
        Integer[] dp = new Integer[cost.length];
        return Math.min(helper(cost, 0, dp), helper(cost, 1, dp));
    }
}