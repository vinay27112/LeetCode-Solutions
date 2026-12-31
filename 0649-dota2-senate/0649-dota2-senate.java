class Solution {
    public String predictPartyVictory(String senate) {
        int n = senate.length();
        Queue<Integer> radiant = new ArrayDeque<>();
        Queue<Integer> dire = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            if (senate.charAt(i) == 'R')
                radiant.add(i);
            else
                dire.add(i);
        }
        while((!radiant.isEmpty()) && (!dire.isEmpty())){
            if(radiant.peek() < dire.peek()){
                dire.remove();
                int index = radiant.remove();
                radiant.add(index + n);
            }
            else{
                radiant.remove();
                int index = dire.remove();
                dire.add(index + n);
            }
        }
        return radiant.isEmpty() ? "Dire" : "Radiant";
    }
}