class Solution {
    public int majorityElement(int[] nums) {
        int counter = 0;
        int val = nums[0];
        for(int num : nums){
            if(counter == 0) val = num;
            if(num == val) counter++;
            else counter--;
        }
        return val;
    }
}