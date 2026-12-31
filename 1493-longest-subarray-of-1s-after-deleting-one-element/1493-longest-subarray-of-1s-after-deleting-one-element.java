class Solution {
    public int longestSubarray(int[] nums) {
        int l = 0, count = 0, len = 0;
        for(int i = 0; i < nums.length; i++){
            if(nums[i] == 0) count++;
            while(count > 1){
                if(nums[l] == 0) count--;
                l++;
            }
            len = Math.max(len, i - l);
        }
        return len;
    }
}