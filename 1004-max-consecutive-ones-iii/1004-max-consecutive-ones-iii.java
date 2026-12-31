class Solution {
    public int longestOnes(int[] nums, int k) {
        int n = 0, maxN = Integer.MIN_VALUE, l = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 0)
                k--;
            n++;
            while (k < 0) {
                if (nums[l] == 0)
                    k++;
                n--;
                l++;
            }
            maxN = Math.max(maxN, n);
        }
        return maxN;
    }
}