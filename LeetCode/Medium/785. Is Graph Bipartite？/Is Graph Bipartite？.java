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

        for(int i=0;i<color.length;i++){
            System.out.println("위치 : " + i + " 색깔  :" + color[i]);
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
        System.out.println("현재 숫자: " + now + " 이전 색깔 : " + beforeColor + " 현재 색깔 : " + nowColor);
        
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