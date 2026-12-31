class Solution {
    public void dfs(int room, List<List<Integer>> rooms, boolean[] visited) {
        visited[room] = true;
        for(Integer key : rooms.get(room)){
            if(!visited[key]){
                dfs(key, rooms, visited);
            }
        }
    }
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        boolean[] visited = new boolean[rooms.size()];
        visited[0] = true;
        dfs(0, rooms , visited);
        for(boolean visit : visited){
            if(!visit) return false;
        }
        return true;
    }
}