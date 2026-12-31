class Solution {
    public int helper(int[] nums, int i, int prev, int[][] dp) {
        if (i == nums.length)
            return 0;
        if (dp[i][prev + 1] != -1)
            return dp[i][prev + 1];
        int take = 0;
        int skip = helper(nums, i + 1, prev, dp);
        if (prev == -1 || nums[i] > nums[prev]) {
            take = 1 + helper(nums, i + 1, i, dp);
        }
        return dp[i][prev + 1] = Math.max(take, skip);
    }

    public int lengthOfLIS(int[] nums) {
        int[][] dp = new int[nums.length][nums.length];
        for (int i = 0; i < dp.length; i++)
            for (int j = 0; j < dp[0].length; j++)
                dp[i][j] = -1;
        return helper(nums, 0, -1, dp);
    }
}