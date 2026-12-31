class Solution {
    public int helper(int[][] grid, int i, int j, Integer[][] dp) {
        if ((i >= grid.length - 1) && (j >= grid[i].length - 1)) {
            return grid[i][j];
        }
        if (dp[i][j] != null)
            return dp[i][j];
        if (i >= grid.length - 1) {
            return dp[i][j] = grid[i][j] + helper(grid, i, j + 1, dp);
        }
        if (j >= grid[i].length - 1) {
            return dp[i][j] = grid[i][j] + helper(grid, i + 1, j, dp);
        }
        int bottom = grid[i][j] + helper(grid, i + 1, j, dp);
        int right = grid[i][j] + helper(grid, i, j + 1, dp);
        return dp[i][j] = Math.min(right, bottom);
    }

    public int minPathSum(int[][] grid) {
        Integer[][] dp = new Integer[grid.length][grid[0].length];
        return helper(grid, 0, 0, dp);
    }
}