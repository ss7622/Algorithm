import java.util.*;
class Solution {
    public String solution(String[] participant, String[] completion) {
        Map<String, Integer> par = new HashMap<String, Integer>();
        
        
        for(String p : participant){
            if(par.containsKey(p)){
                par.put(p, par.get(p) + 1);
            }else{
                par.put(p, 1);
            }
        }
        
        for(String c : completion){
            par.put(c, par.get(c) - 1);
        }
        
        Set<String> keys = par.keySet();
        
        for(String key : keys){
            if(par.get(key)!=0){
                return key;
            }
        }
        
        return "";
    }
}