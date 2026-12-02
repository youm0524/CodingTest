import java.util.*;
class Solution {
    public int[] solution(int brown, int yellow) {
        int[] answer = new int[2];
        
        int total = brown + yellow;
        for(int h = 3; h*h<=total; h++){
            if(total%h==0){
                int w = total/h;
                if((w-2)*(h-2)==yellow){
                    answer[0] = Math.max(w,h);
                    answer[1] = Math.min(w,h);
                }
            }
        }
        return answer;
    }
}