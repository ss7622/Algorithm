import java.util.*;
class Solution {
    boolean solution(String s) {
        boolean answer = true;

        char[] x = s.toCharArray();
        
        Stack<Character> left = new Stack<>();
        Stack<Character> right = new Stack<>();
        
        for(char a : x){
            left.push(a);
        }
        
        while(!left.isEmpty()){
            char now = left.pop();
            
            if(now == ')'){
                right.push(now);
            }
            else{
                if(right.isEmpty()) return false;
                right.pop();
            }
        }
        
        if(!right.isEmpty()) return false;

        return true;
    }
}