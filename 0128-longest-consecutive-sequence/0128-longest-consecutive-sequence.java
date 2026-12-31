class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }
        int count = 0;
        for (int num : set) {
            if (set.contains(num - 1))
                continue;
            int length = 1;
            int current = num;
            while (set.contains(current + 1)) {
                length++;
                current += 1;
            }
            count = Math.max(length, count);
        }
        return count;
    }
}