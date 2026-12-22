import java.util.*;
class Solution {
    boolean[] visited;
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        visited = new boolean[rooms.size()];

        visited[0] = true;
        dfs(rooms, 0);

        for(boolean a : visited){
            if(!a) return false;
        }
        return true;
    }
    public void dfs(List<List<Integer>> rooms, int now){
        List<Integer> room = rooms.get(now);
        for(int i=0;i<room.size();i++){
            if(!visited[room.get(i)]){
                visited[room.get(i)] = true;
                dfs(rooms, room.get(i));
            }
        }
    }
}