import java.util.*;
class Solution {
    static boolean[] visited;
    static int answer = 0;
    public int solution(int k, int[][] dungeons) {
        visited = new boolean[dungeons.length];
        int cnt = 0;
        dfs(k, cnt, dungeons);
        
        return answer;
    }
    public void dfs(int k, int cnt, int[][] dungeons){
        answer = Math.max(cnt, answer);
        for(int i = 0; i<dungeons.length; i++){
            if(visited[i])continue;
            if(dungeons[i][0]>k)continue;
            visited[i] = true;
            dfs(k-dungeons[i][1], cnt+1, dungeons);
            //System.out.println(cnt);
            visited[i] = false;
        }
    }
}