import java.util.*;
class Solution {
    boolean[] visited;
    Map<Integer, Integer> can;
    int num = 0;
    public int solution(int[] nums) {
        visited = new boolean[nums.length];
        can = new HashMap<Integer, Integer>();
        
        return dfs(nums, 0, 0, 0);
    }
    
    public int dfs(int[] nums, int depth, int sum, int now){
        int s = 0;
        if(depth == 3){
            if(can.containsKey(sum)) return can.get(sum);
            if(valid(sum)){
                can.put(sum, 1);
                return 1;
            }
            can.put(sum, 0);
            return 0;
        }
        for(int i=now;i<nums.length;i++){
            if(!visited[i]){
                visited[i] = true;
                s += dfs(nums, depth + 1, sum + nums[i], i+1);
                visited[i] = false;
            }
        }
        return s;
    }
    
    public boolean valid(int x){
        for(int i=2;i<=Math.sqrt(x);i++){
            if(x % i == 0) return false;
        }
        return true;
    }
}