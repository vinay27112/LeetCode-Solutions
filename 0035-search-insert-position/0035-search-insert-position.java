class Solution {
    public int binarySearch(int[] nums, int target, int left, int right) {
        if (left > right) {
            return left; 
        }
        int mid = left + (right - left) / 2;
        if (nums[mid] == target)
            return mid;
        if (target < nums[mid]) {
            return binarySearch(nums, target, left, mid - 1);
        }

        return binarySearch(nums, target, mid + 1, right);

    }

    public int searchInsert(int[] nums, int target) {
        int left = 0, right = nums.length - 1;
        return binarySearch(nums, target, left, right);
    }
}