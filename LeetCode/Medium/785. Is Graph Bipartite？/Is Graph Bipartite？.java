import java.util.*;
class Solution {
    int[] color;
    public boolean isBipartite(int[][] graph) {
        color = new int[graph.length+1];

        for(int i=0;i<=graph.length;i++){
            color[i] = 100;
        }

        for(int i=0;i<graph.length;i++){
            if(color[i] == 100){
                color[i] = 0;
                if(!dfs(0, graph, i)) return false;
            }
        }

        return true;
    }

    public boolean dfs(int beforeColor, int[][] graph, int now){
        int nowColor = 100;
        
        if(beforeColor == 1){
            nowColor = 0;
        }else{
            nowColor = 1;
        }
        
        for(int i=0;i<graph[now].length;i++){
            if(color[graph[now][i]] == 100){
                color[graph[now][i]] = nowColor;
                
                boolean re = dfs(nowColor, graph, graph[now][i]);
                if(!re) return false;
            }
            else if(color[graph[now][i]] != nowColor) return false;
        }

        return true;
    }
}