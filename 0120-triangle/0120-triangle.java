class Solution {
    public int helper(List<List<Integer>> triangle, int i, int j, Integer[][] dp){
        if(i >= triangle.size() - 1) return triangle.get(i).get(j);
        if(dp[i][j] != null) return dp[i][j];
        int left = triangle.get(i).get(j) + helper(triangle, i + 1, j + 1, dp);
        int right = triangle.get(i).get(j) + helper(triangle, i + 1, j, dp);
        return dp[i][j] = Math.min(left,right);
    }
    public int minimumTotal(List<List<Integer>> triangle) {
        Integer[][] dp = new Integer[triangle.size()][triangle.size()];
        return helper(triangle, 0, 0, dp);
    }
}