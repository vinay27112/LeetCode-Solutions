class Solution {
    public int pivotIndex(int[] nums) {
        int[] arr1 = new int[nums.length + 1];
        arr1[0] = 0;
        int[] arr2 = new int[nums.length + 1];
        arr2[arr2.length - 1] = 0;
        for (int i = 1; i < arr1.length; i++) {
            arr1[i] = nums[i - 1] + arr1[i - 1];
        }
        for (int i = arr2.length - 2; i >= 0; i--) {
            arr2[i] = nums[i] + arr2[i + 1];
        }
        for (int i = 0; i < nums.length; i++) {
            if (arr1[i] == arr2[i + 1]) {
                return i;
            }
        }
        return -1;
    }
}