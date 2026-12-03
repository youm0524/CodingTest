import java.util.*;

class Solution {
    public int solution(int n, int[][] wires) {
        int answer = Integer.MAX_VALUE;
        //양방향 그래프 선언과 초기화
        List<List<Integer>> graph = new ArrayList<>();
        for(int i = 0; i<=n; i++){
            graph.add(new ArrayList<>());
        }
        for(int[] wire : wires){
            int a = wire[0];
            int b = wire[1];
            graph.get(a).add(b);
            graph.get(b).add(a);
        }
        
        //간선을 끊어준다고 생각
        for(int[] wire : wires){
            int cnt = 1;
            int a = wire[0];
            int b = wire[1];
            List<Integer> li = graph.get(a);
            boolean[] visited = new boolean[n+1];
            Queue<Integer> queue = new LinkedList<>();
            queue.add(a);
            visited[a] = true;
            
            
            while(!queue.isEmpty()){
                int start = queue.poll();
                List<Integer> cur = graph.get(start);
                for(int c : cur){
                    if(start == a && c == b) continue;
                    if(start == b && c == a) continue;
                    if(!visited[c]){
                        queue.add(c);
                        visited[c] = true;
                        cnt++;
                    }
                }
            }
            int diff = Math.abs(cnt - (n - cnt));
            answer = Math.min(answer, diff);
        }
        
        return answer;
    }
}