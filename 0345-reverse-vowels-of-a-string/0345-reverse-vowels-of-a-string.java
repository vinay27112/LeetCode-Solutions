class Solution {
    public String reverseVowels(String s) {
        StringBuilder sb = new StringBuilder(s);
        int i = 0, j = sb.length() - 1;
        while (i < j) {
            if ("aeiouAEIOU".indexOf(sb.charAt(i)) == -1)
                i++;
            if ("aeiouAEIOU".indexOf(sb.charAt(j)) == -1)
                j--;
            if (("aeiouAEIOU".indexOf(sb.charAt(i)) > -1) && ("aeiouAEIOU".indexOf(sb.charAt(j)) > -1)) {
                char temp = sb.charAt(i);
                sb.setCharAt(i, sb.charAt(j));
                sb.setCharAt(j, temp);
                i++;
                j--;
            }
        }
        return sb.toString();
    }
}