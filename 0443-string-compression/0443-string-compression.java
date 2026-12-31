class Solution {
    public int compress(char[] chars) {
        int j = 0, w = 0;
        for (int i = 1; i <= chars.length; i++) {
            if (i == chars.length || chars[i] != chars[j]) {
                int count = i - j;
                chars[w++] = chars[j];
                if (count > 1) {
                    String str = String.valueOf(count);
                    for (char c : str.toCharArray()) {
                        chars[w++] = c;
                    }
                }
                j = i;
            }
        }
        return w;
    }
}