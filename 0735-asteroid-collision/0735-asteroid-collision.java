class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> st = new Stack<>();
        for (int asteroid : asteroids) {
            if (st.isEmpty()) {
                st.push(asteroid);
                continue;
            }
            boolean alive = true;
            while (!(st.isEmpty()) && st.peek() > 0 && asteroid < 0) {
                if (st.peek() > -(asteroid)) {
                    alive = false;
                    break;
                } else if (st.peek() < -(asteroid)) {
                    st.pop();
                } else {
                    st.pop();
                    alive = false;
                    break;
                }
            }
            if (alive)
                st.push(asteroid);
        }
        int[] result = new int[st.size()];
        for (int i = 0; i < st.size(); i++) {
            result[i] = st.get(i);
        }
        return result;
    }
}