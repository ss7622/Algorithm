import java.util.*;
class Solution {
    public boolean solution(String[] phone_book) {
        boolean answer = true;
        
        Arrays.sort(phone_book);
        
        for(int i=0;i<phone_book.length-1;i++){
            char[] a = phone_book[i].toCharArray();
            char[] b = phone_book[i+1].toCharArray();
            int cnt  = 0;
            for(int j=0;j<a.length;j++){
                if(a[j] != b[j]){
                    break;
                }
                cnt++;
            }
            if(cnt == a.length) return false;
            cnt = 0;
        }
        return answer;
    }
}