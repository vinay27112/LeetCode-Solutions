class Solution {
    public int helper(int n, Integer[] dp){
        if(n == 0) return 0;
        if(n == 1 || n == 2) return 1;
        if(dp[n] != null) return dp[n];
        return dp[n] = helper(n-3, dp) + helper(n-2, dp) + helper(n-1,dp);
    }
    public int tribonacci(int n) {
        Integer[] dp = new Integer[n+1];
        return helper(n,dp);
    }
}