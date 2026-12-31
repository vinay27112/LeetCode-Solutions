class Solution {
    public static int findMax(int[] arr) {
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }

    public static boolean helper(int[] piles, int mid, int h){
        int time = 0;
        for(int i : piles){
            time += i/mid;
            if(i % mid != 0) time++;
        }
            if(time>h) return false;
            return true;
    }

    public int minEatingSpeed(int[] piles, int h) {
        int low = 1, high = findMax(piles);
        while(low<high){
            int mid = low + (high - low)/2;
            if(helper(piles, mid, h)) high = mid;
            else low = mid + 1; 
        }
        return low;
    }
}