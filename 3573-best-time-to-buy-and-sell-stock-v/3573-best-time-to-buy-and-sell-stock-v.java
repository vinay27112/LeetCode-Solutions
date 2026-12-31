import java.util.Arrays;

public class Solution {
    private Long[][][] memo;
    private final long INF = (long) 1e14; 
    public long maximumProfit(int[] prices, int k) {
        int n = prices.length;
        if (n == 0) return 0;
        int maxK = Math.min(k, n / 2);
        
        memo = new Long[n][maxK + 1][3];
        return solve(0, maxK, 0, prices);
    }
    private long solve(int index, int transactionsLeft, int state, int[] prices) {
        if (index >= prices.length) {
            return state == 0 ? 0 : -INF;
        }

        if (memo[index][transactionsLeft][state] != null) {
            return memo[index][transactionsLeft][state];
        }
        long skip = solve(index + 1, transactionsLeft, state, prices);
        long act = -INF;

        if (state == 0) {
            if (transactionsLeft > 0) {
                long enterLong = solve(index + 1, transactionsLeft - 1, 1, prices);
                if (enterLong != -INF) {
                    enterLong -= prices[index];
                }
                long enterShort = solve(index + 1, transactionsLeft - 1, 2, prices);
                if (enterShort != -INF) {
                    enterShort += prices[index];
                }
                
                act = Math.max(enterLong, enterShort);
            }
        } else if (state == 1) {
            long sellLong = solve(index + 1, transactionsLeft, 0, prices);
            if (sellLong != -INF) {
                act = prices[index] + sellLong;
            }
        } else if (state == 2) {
            long coverShort = solve(index + 1, transactionsLeft, 0, prices);
            if (coverShort != -INF) {
                act = -prices[index] + coverShort;
            }
        }

        return memo[index][transactionsLeft][state] = Math.max(skip, act);
    }
}