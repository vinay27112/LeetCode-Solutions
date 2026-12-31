class Solution {
    public double findMaxAverage(int[] nums, int k) {
        double maxVal = Integer.MIN_VALUE;
        double val = 0;
        for(int i = 0; i < k; i++){
            val += nums[i];
        }
        maxVal = Math.max(val,maxVal);
        for(int i = k; i < nums.length; i++){
            val += nums[i];
            val -= nums[i-k];
            maxVal = Math.max(val,maxVal);
        }
        return maxVal/k;
    }
}