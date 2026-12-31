import java.util.*;
class Solution {
    public int helper(String[] strs, int m, int n, int i, Integer[][][] memo) {
        if(i == strs.length) return 0;
        if(memo[i][m][n] != null) return memo[i][m][n];
        int pick = 0;
        int skip = helper(strs, m, n, i + 1, memo);
        int countOfZero = strs[i].length() - strs[i].replace("0", "").length(); 
        int countOfOne = strs[i].length() - strs[i].replace("1", "").length();
        if(countOfZero <= m && countOfOne <= n){
            pick = helper(strs, m - countOfZero, n - countOfOne, i + 1, memo) + 1;
        }
        memo[i][m][n] = Math.max(pick, skip);
        return Math.max(pick, skip);
    }
    public int findMaxForm(String[] strs, int m, int n) {
        Integer[][][] memo = new Integer[strs.length][m+1][n+1];
        return helper(strs,m,n,0,memo);
    }
}
