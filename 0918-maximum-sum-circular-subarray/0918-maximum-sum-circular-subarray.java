class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int total = 0;
        int currMax = 0; int maxSum = nums[0];
        int currMin = 0; int minSum = nums[0];
        for(int i : nums){
            total += i;
            currMax = Math.max(i,currMax+i);
            maxSum = Math.max(currMax,maxSum);

            currMin = Math.min(i,currMin+i);
            minSum = Math.min(currMin,minSum);
        }
        if(maxSum < 0) return maxSum;
        return Math.max(maxSum,total-minSum);
    }
}