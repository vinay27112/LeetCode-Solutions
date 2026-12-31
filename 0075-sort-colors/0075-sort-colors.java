class Solution {
    public void sortColors(int[] nums) {
	        // int a = 0, b = nums.length-1;
	        // for(int i=0;i<nums.length;i++){
	        //     if(nums[a]> nums[b]){
	        //         int temp = nums[a];
	        //         nums[a] = nums[b];
	        //         nums[b] = temp;
	        //     }
	        //     if(nums[a]==0) a++;
	        //     if(nums[b]==2) b--;
	        // }

            int init = 0, mid = 0, end = nums.length-1;
            while(mid<=end){
                if(nums[mid]==0){
                    int temp = nums[mid];
                    nums[mid] = nums[init];
                    nums[init] = temp;
                    init++;mid++;
                }
                else if(nums[mid]==2){
                    int temp = nums[mid];
                    nums[mid] = nums[end];
                    nums[end] = temp;
                    end--;
                }
                else mid++;
            }
            }
	    }
