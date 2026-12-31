class Solution {
    public int largestAltitude(int[] gain) {
        int[] prefixSum = new int[gain.length + 1];
        prefixSum[0] = 0;
        for (int i = 1; i < prefixSum.length; i++) {
            prefixSum[i] = gain[i-1] + prefixSum[i - 1];
        }
        int highest = 0;
        for (int i = 0; i < prefixSum.length; i++) {
            highest = Math.max(highest, prefixSum[i]);
        }
        return highest;
    }
}