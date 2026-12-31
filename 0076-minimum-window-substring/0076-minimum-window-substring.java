class Solution {
    public String minWindow(String s, String t) {
        int minLength = Integer.MAX_VALUE;
        int start = 0;
        HashMap<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < t.length(); i++) {
            map.put(t.charAt(i), map.getOrDefault(t.charAt(i), 0) + 1);
        }
        int l = 0;
        int matched = 0;
        for (int r = 0; r < s.length(); r++) {
            //add
            if (map.containsKey(s.charAt(r))) {
                map.put(s.charAt(r), map.get(s.charAt(r)) - 1);
                if (map.get(s.charAt(r)) == 0) {
                    matched++;
                }
            }
            while (matched == map.size()) {
                if ((r - l + 1) < minLength) {
                    start = l;
                    minLength = r - l + 1;
                }
                //update
                if (map.containsKey(s.charAt(l))) {
                    if (map.get(s.charAt(l)) == 0) {
                        matched--;
                    }
                    map.put(s.charAt(l), map.get(s.charAt(l)) + 1);
                }
                l++;
            }
        }
        return minLength == Integer.MAX_VALUE ? "" : s.substring(start, start + minLength);
    }
}