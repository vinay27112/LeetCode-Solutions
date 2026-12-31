class Solution {
    public String decodeString(String s) {
        Stack<Character> st = new Stack<>();
        for (char c : s.toCharArray()) {
            st.push(c);
            if (st.peek().equals(']')) {
                st.pop();
                StringBuilder temp = new StringBuilder();
                while (!st.peek().equals('[')) {
                    temp.append(st.peek());
                    st.pop();
                }
                st.pop();
                int n = 0, multiplier = 1;
                while(!st.isEmpty() && Character.isDigit(st.peek())){
                    n += (st.peek() - '0') * multiplier;
                    multiplier *= 10;
                    st.pop();
                }
                temp = temp.reverse();
                for (int i = 0; i < n; i++) {
                    for (int j = 0; j < temp.length(); j++) {
                        st.push(temp.charAt(j));
                    }
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        while (!st.isEmpty()) {
            sb.append(st.pop());
        }
        sb.reverse();
        return sb.toString();
    }
}