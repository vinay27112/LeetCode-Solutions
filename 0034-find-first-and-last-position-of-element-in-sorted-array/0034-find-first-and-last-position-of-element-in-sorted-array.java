class Solution {
    public int[] searchRange(int[] nums, int target) {
        int start = boundSearch(nums,target,true);
        int end = boundSearch(nums,target,false);
        int[] ans = {start, end};
        return ans;
    }
    public int boundSearch(int[] nums, int target, boolean firstOccur){
        int start = 0;
        int end = nums.length - 1;
        int ans = -1;
        while(start <= end){
            int mid = start + (end-start)/2;
            if(target < nums[mid]){
                end = mid - 1;
            }
            else if(target > nums[mid]){
                start = mid + 1;
            }
            else{
                ans = mid;
                if(firstOccur){
                    end = mid - 1;
                } 
                else{
                    start = mid + 1;
                }
            }
        }
        return ans;
    } 
}