class Solution {
    public boolean isHappy(int n) {
        HashSet<Integer> seen = new HashSet<>();
        int num = n;
        while(num != 1){
            if(!seen.add(num)) return false;
            num = nextNumber(num);
        }
        return true;
    }

    int nextNumber(int n) {
        int sum = 0;
        while (n > 0) {
            int digit = n % 10;
            sum += digit * digit;
            n /= 10;
        }
        return sum;
    }
}