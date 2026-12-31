class Solution {
    public boolean wordPattern(String pattern, String s) {
        String[] arr = s.split(" ");
        if (pattern.length() != arr.length)
            return false;
        HashMap<Character, String> map = new HashMap<>();
        HashMap<String, Character> map2 = new HashMap<>();
        for (int i = 0; i < pattern.length(); i++) {
            if (!(map.containsKey(pattern.charAt(i)))) {
                map.put(pattern.charAt(i), arr[i]);
            }
            if (!(map2.containsKey(arr[i]))) {
                map2.put(arr[i], pattern.charAt(i));
            }
            if (!map.get(pattern.charAt(i)).equals(arr[i]) ||
                    !map2.get(arr[i]).equals(pattern.charAt(i))) {
                return false;
            }
        }
        return true;
    }
}