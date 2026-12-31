class Solution {
    public boolean isSubsequence(String s, String t) {
        int j = 0;
        int n = s.length();
        for (int i = 0; i < t.length(); i++) {
            if (n == 0)
                break;
            if (s.charAt(j) == t.charAt(i)) {
                n--;
                j++;
            }
        }
        return n == 0;
    }
}