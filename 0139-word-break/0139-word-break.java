class Solution {
    public boolean helper(String s, List<String> wordDict, int i, Boolean[] dp) {
        if (i >= s.length())
            return true;
        if(dp[i] != null) return dp[i];
        for (String word : wordDict) {
            boolean match = true;
            if (i + word.length() <= s.length()) {
                for (int j = 0; j < word.length(); j++) {
                    if (s.charAt(i + j) != word.charAt(j)) {
                        match = false;
                        break;
                    }
                }
            } else
                match = false;
            if (match && (helper(s, wordDict, i + word.length(),dp))) {
                return dp[i] = true;
            }
        }
        return dp[i] = false;
    }

    public boolean wordBreak(String s, List<String> wordDict) {
        Boolean[] dp = new Boolean[s.length()];
        return helper(s, wordDict, 0, dp);
    }
}