class Solution {
    public int maxArea(int[] height) {
        int i = 0, j = height.length - 1;
        int max = 0;
        while (i < j) {
            int w = j - i;
            int h = height[i] <= height[j] ? height[i] : height[j];
            int area = w * h;
            max = Math.max(area,max);
            if(height[i] < height[j]) i++;
            else j--;
        }
        return max;
    }
}