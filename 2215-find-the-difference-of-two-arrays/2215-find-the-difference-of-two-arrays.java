class Solution {
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        List<List<Integer>> list = new ArrayList<>();
        HashSet<Integer> set1 = new HashSet<>();
        HashSet<Integer> set2 = new HashSet<>();
        for (int num : nums1)
            set1.add(num);
        for (int num : nums2)
            set2.add(num);
        List<Integer> only1 = new ArrayList<>();
        for (int num : set1) {
            if (!set2.contains(num))
                only1.add(num);
        }
        list.add(0, only1);
        List<Integer> only2 = new ArrayList<>();
        for (int num : set2) {
            if (!set1.contains(num))
                only2.add(num);
        }
        list.add(1, only2);
        return list;
    }
}