class Solution {
    public int helper(int[][] obstacleGrid, int i, int j, Integer[][] dp) {
        if (i >= obstacleGrid.length || j >= obstacleGrid[0].length)
            return 0;
        if (i < obstacleGrid.length && j < obstacleGrid[0].length && obstacleGrid[i][j] == 1)
            return 0;
        if (dp[i][j] != null)
            return dp[i][j];
        if (i == obstacleGrid.length - 1 && j == obstacleGrid[0].length - 1)
            return 1;
        int down = helper(obstacleGrid, i + 1, j, dp);
        int right = helper(obstacleGrid, i, j + 1, dp);
        return dp[i][j] = down + right;
    }

    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        Integer[][] dp = new Integer[obstacleGrid.length][obstacleGrid[0].length];
        return helper(obstacleGrid, 0, 0, dp);
    }
}