class Solution {
    public List<List<Integer>> kSmallestPairs(int[] nums1, int[] nums2, int k) {
        List<List<Integer>> list = new ArrayList<>();
        HashSet<String> set = new HashSet<>();
        PriorityQueue<int[]> pq = new PriorityQueue<>(
                (a, b) -> (nums1[a[0]] + nums2[a[1]]) - (nums1[b[0]] + nums2[b[1]]));
        pq.add(new int[] { 0, 0 });
        while (k > 0 && !pq.isEmpty()) {
            int[] pair = pq.poll();
            list.add(Arrays.asList(nums1[pair[0]], nums2[pair[1]]));
            int i = pair[0];
            int j = pair[1];
            if (i < nums1.length - 1) {
                String key = (i + 1) + "," + j;
                if (set.add(key))
                    pq.add(new int[] { i + 1, j });
            }
            if (j < nums2.length - 1) {
                String key = i + "," + (j + 1);
                if (set.add(key))
                    pq.add(new int[] { i, j + 1 });
            }
            k--;
        }
        return list;
    }
}