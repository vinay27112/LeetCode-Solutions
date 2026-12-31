class Solution {
    public void dfs(int city, int[][] isConnected, boolean[] visited) {
        visited[city] = true;
        for (int i = 0; i < isConnected[city].length; i++) {
            if (isConnected[city][i] == 1 && !visited[i])
                dfs(i, isConnected, visited);
        }
    }

    public int findCircleNum(int[][] isConnected) {
        boolean[] visited = new boolean[isConnected.length];
        int count = 0;
        for (int i = 0; i < visited.length; i++) {
            if (!visited[i]) {
                count++;
                dfs(i, isConnected, visited);
            }
        }
        return count;
    }
}