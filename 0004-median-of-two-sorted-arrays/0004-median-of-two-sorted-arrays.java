class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int[] result = new int[nums1.length + nums2.length];
        int l = 0, r = 0;
        //while (l < nums1.length || r < nums2.length) {
        for (int i = 0; i < result.length; i++) {
            if (l < nums1.length && r < nums2.length) {
                if (nums1[l] < nums2[r]) {
                    result[i] = nums1[l];
                    //i++;
                    l++;
                } else {
                    result[i] = nums2[r];
                    //i++;
                    r++;
                }
            } else if (l < nums1.length) {
                result[i] = nums1[l];
                //i++;
                l++;
            } else if (r < nums2.length) {
                result[i] = nums2[r];
                //i++;
                r++;
            }
        }
        double median = result.length % 2 == 0
                ? ((long) result[result.length / 2] + (long) result[result.length / 2 - 1]) / 2.0
                : result[result.length / 2];
        return median;
    }
}