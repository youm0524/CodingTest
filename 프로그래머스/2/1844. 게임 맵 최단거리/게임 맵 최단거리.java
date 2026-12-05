import java.util.*;
class Solution {
    static int[] dx = {0,1,0,-1};
    static int[] dy = {-1,0,1,0};
    static int n;
    static int m;
    static boolean[][] visited;
    public int solution(int[][] maps) {
        int answer = -1;
        n = maps.length;
        m = maps[0].length;
        visited = new boolean[n][m];
        answer = bfs(0,0,maps);
        
        //System.out.println(cnt);
        return answer;
    }
    public int bfs(int a, int b, int[][] maps){
        int cnt = 1;
        Queue<int[]> queue = new LinkedList<>();
        queue.add(new int[]{a,b,cnt});
        visited[a][b] = true;
        while(!queue.isEmpty()){
            int[] tmp = queue.poll();
            int x = tmp[0];
            int y = tmp[1];
            int count = tmp[2];
            //System.out.println(count);
            if(x==n-1 && y ==m-1){
                // cnt = count;
                // break;
                return count;
            }
            for(int i = 0; i<4; i++){
                int nx = x+dx[i];
                int ny = y+dy[i];
                if(nx>=0 && nx<n && ny>=0 && ny<m && maps[nx][ny]==1
                  && !visited[nx][ny]){
                    visited[nx][ny] = true;
                    queue.add(new int[]{nx,ny,count+1});
                }
            }
        }
        return -1;
    }
}