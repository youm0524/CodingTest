import java.util.*;
class Solution {
    public int solution(String[][] clothes) {
        int answer = 1;
        Map<String, List<String>> map = new HashMap<>();
        
        for(String[] clothe : clothes){
            String kind = clothe[1];
            String clo = clothe[0];
            
            if(!map.containsKey(kind)){
                map.put(kind,new ArrayList<>());
            }
            map.get(kind).add(clo);
        }
        Set<String> keys = map.keySet();
        for(String key : keys){
            answer *= (map.get(key).size() + 1);
        }
        return answer-1;
    }
}