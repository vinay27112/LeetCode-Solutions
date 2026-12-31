class Solution {
    public int uniquePaths(int m, int n, int[][] dp) {
        if (m == 1 || n == 1) {
            return 1;
        }
        if (dp[m][n] != 0){
            return dp[m][n];
        }
        int right = uniquePaths(m - 1, n, dp);
        int down = uniquePaths(m, n - 1, dp);
        dp[m][n] = right + down;
        return right + down;
    }

    public int uniquePaths(int m, int n) {
        int[][] dp = new int[m + 1][n + 1];
        return uniquePaths(m, n, dp);
    }
}