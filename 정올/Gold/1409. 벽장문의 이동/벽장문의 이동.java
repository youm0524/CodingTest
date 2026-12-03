
import java.io.*;
import java.util.*;

public class Main {
    static int n;
    static int left, right;
    static int m;
    static int[] arr;
    static int answer = Integer.MAX_VALUE;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in)
        );

        // 전체 벽장 개수
        n = Integer.parseInt(br.readLine());

        // 처음 열려 있는 두 벽장
        StringTokenizer st = new StringTokenizer(br.readLine());
        left = Integer.parseInt(st.nextToken());
        right = Integer.parseInt(st.nextToken());

        // 사용해야 하는 벽장 개수
        m = Integer.parseInt(br.readLine());

        // 벽장 사용 순서
        arr = new int[m];

        for(int i = 0; i < m; i++){
            arr[i] = Integer.parseInt(br.readLine());
        }
        // 여기부터 풀이 작성
        dfs(0,left, right, 0);
        System.out.println(answer);
    }
    public static void dfs(int idx, int left, int right, int cnt){
        if(idx == m){
            answer = Math.min(answer, cnt);
            return;
        }
        int l_diff = Math.abs(left-arr[idx]);
        int r_diff = Math.abs(right-arr[idx]);

        dfs(idx+1, arr[idx], right, cnt+l_diff);
        dfs(idx+1, left, arr[idx], cnt+r_diff);
    }
}