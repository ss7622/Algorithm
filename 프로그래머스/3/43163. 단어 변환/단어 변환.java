import java.util.*;
class Solution {
    public int solution(String begin, String target, String[] words) {
        boolean[] visited = new boolean[words.length];
        Queue<Node> que = new ArrayDeque<>();
        
        que.add(new Node(begin, 0));
        while(!que.isEmpty()){
            Node node = que.poll();
            if(node.getValue().equals(target)) return node.getDepth();
            
            for(int i=0;i<words.length;i++){
                if(!visited[i] && check(words[i], node.getValue())){
                    visited[i] = true;
                    que.add(new Node(words[i], node.getDepth() + 1));
                }
            }
            
        }
        return 0;
        
    }
    
    public boolean check(String a, String b){
        int cnt = 0 ;
        
        for(int i = 0; i < a.length();i++){
            if(a.charAt(i) != b.charAt(i)){
                cnt++;
            }
            if(cnt > 1) return false;
        }
        return true;
    }
}

class Node{
    String value;
    int depth;
    
    public Node(String value, int depth){
        this.value = value;
        this.depth = depth; 
    }
    
    public String getValue(){
        return value;
    }
    public int getDepth(){
        return depth;
    }
}