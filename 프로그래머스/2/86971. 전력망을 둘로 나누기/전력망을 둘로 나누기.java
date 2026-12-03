import java.util.*;

class Solution {
    static List<List<Integer>> graph = new ArrayList<>();
    static boolean[] visited;

    public int solution(int n, int[][] wires) {
        int answer = Integer.MAX_VALUE;
        //양방향 그래프 선언과 초기화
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
            int cnt = 0;
            int a = wire[0];
            int b = wire[1];
            List<Integer> li = graph.get(a);
            visited = new boolean[n+1];
            
            cnt = dfs(a,a,b);
            
            int diff = Math.abs(cnt - (n - cnt));
            answer = Math.min(answer, diff);
        }
        
        return answer;
    }
    public int dfs(int cur, int a, int b){
        visited[cur] = true;
        int cnt = 1;

        List<Integer> list = graph.get(cur);
        
        for(int li : list){
            if(visited[li])continue;
            if(cur == a && li == b)continue;
            if(cur == b && li == a)continue;
            int result = dfs(li, a, b);

            cnt += result;
            
        }
        return cnt;
    }
}