class Solution {
    public int findNumbers(int[] nums) {
        int count = 0;
        for(int i : nums){
            if(even(i)){
                count++;
            }
        }
        return count;
    }
    public boolean even(int num){
        int nod = (int)(Math.log10(num) + 1);
        return nod%2 == 0;
    }

}