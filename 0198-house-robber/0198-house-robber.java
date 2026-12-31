class Solution {
    public int helper(int[] nums, int i, Integer[] dp){
        if(i >= nums.length) return 0;
        if(dp[i] != null) return dp[i];
        int one = helper(nums, i + 1, dp);
        int two = nums[i] + helper(nums, i + 2, dp);
        return dp[i] = Math.max(one, two);
    }
    public int rob(int[] nums) {
        Integer[] dp = new Integer[nums.length];
        return helper(nums, 0, dp);
    }
}