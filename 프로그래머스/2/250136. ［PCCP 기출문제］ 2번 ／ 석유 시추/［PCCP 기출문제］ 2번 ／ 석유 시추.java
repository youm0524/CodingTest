import java.util.*;

class Solution {
    static boolean[][] visited;
    static int[] cols;
    static int[] dx = {-1,0,1,0};
    static int[] dy = {0,1,0,-1};
    static int n;
    static int m;
    public int solution(int[][] land) {
        n = land.length;
        m = land[0].length;
        visited = new boolean[n][m];
        cols = new int[m];
        int answer = 0;
        
        for(int i = 0; i<n; i++){
            for(int j = 0; j<m; j++){
                if(land[i][j]==1 && !visited[i][j]){
                    bfs(i,j,land);
                }
            }
        }
        for(int i = 0; i<m; i++){
            answer = Math.max(answer,cols[i]);
        }
        return answer;
    }
    public void bfs(int i, int j, int[][] land){
        Queue<int[]> queue = new LinkedList<>();
        queue.add(new int[]{i,j});
        visited[i][j] = true;
        int cnt = 0;
        boolean[] col = new boolean[m];
        while(!queue.isEmpty()){
            int[] tmp = queue.poll();
            int x = tmp[0];
            int y = tmp[1];
            cnt++;
            col[y] = true;
            for(int k = 0; k<4; k++){
                int nx = x + dx[k];
                int ny = y + dy[k];
                if(isRange(nx,ny)){
                    if(land[nx][ny]==1 && !visited[nx][ny]){
                        queue.add(new int[]{nx,ny});
                        visited[nx][ny] = true;
                    }
                }
                
            }
        }
        for(int l = 0; l<m; l++){
            if(col[l]){
                //System.out.println(l);
                cols[l]+=cnt;
                //System.out.println(l+" "+cnt);
            }
        }
    }
    public boolean isRange(int nx, int ny){
        if(nx>=0 && nx<n && ny>=0 && ny<m)return true;
        return false;
    }
}