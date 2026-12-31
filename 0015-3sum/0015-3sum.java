class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(nums);
        for (int k = 0; k < nums.length - 2; k++) {
            int remainSum = -(nums[k]);
            if (k > 0 && nums[k] == nums[k - 1])
                continue;
            int i = k + 1;
            int j = nums.length - 1;
            while (i < j) {
                if (nums[i] + nums[j] == remainSum) {
                    List<Integer> triplet = Arrays.asList(nums[k], nums[i], nums[j]);
                    ans.add(triplet);
                    i++;
                    j--;
                    while (i < j && nums[i] == nums[i - 1]) {
                        i++;
                    }

                    while (i < j && nums[j] == nums[j + 1]) {
                        j--;
                    }
                } else if (nums[i] + nums[j] > remainSum)
                    j--;
                else
                    i++;
            }
        }
        return ans;
    }
}