

import java.io.*;
import java.util.*;

public class Main {
    static int n;
    static int[] min;
    static int[][] arr;
    static int[] total;
    static int answer = Integer.MAX_VALUE;
    static List<Integer> li = new ArrayList<>();

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in)
        );

        // 식재료 개수
        n = Integer.parseInt(br.readLine());

        // 최소 영양소 기준 (단백질, 지방, 탄수화물, 비타민)
        min = new int[4];

        StringTokenizer st = new StringTokenizer(br.readLine());

        for(int i = 0; i < 4; i++){
            min[i] = Integer.parseInt(st.nextToken());
        }

        // 식재료별 영양소 4개 + 가격
        arr = new int[n][5];

        for(int i = 0; i < n; i++){
            st = new StringTokenizer(br.readLine());

            for(int j = 0; j < 5; j++){
                arr[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        // 여기부터 풀이 작성

        List<Integer> list = new ArrayList<>();
        total = new int[5];
        boolean[] visited = new boolean[n];
        dfs(0, list, total, visited);
        if(answer == Integer.MAX_VALUE){
            System.out.println(-1);
        }else{
            System.out.println(answer);

            for(int num : li){
                System.out.print((num + 1) + " ");
            }
        }

    }
    public static void dfs(int start, List<Integer> list, int[] total, boolean[] visited){
        // 가지치기
        if(total[4] >= answer) return;
        
        if(total[0]>=min[0] && total[1]>=min[1]&&total[2]>=min[2]&&total[3]>=min[3]){
            if(answer > total[4]){
                answer = total[4];
                li = new ArrayList<>(list);
            }

            return;
        }
        for(int i = start; i<n; i++){
            if(!visited[i]){
                int[] tmp = new int[]{total[0]+arr[i][0], total[1]+arr[i][1], total[2]+arr[i][2],
                total[3]+arr[i][3], total[4]+arr[i][4]};
                visited[i] = true;
                list.add(i);

                dfs(i+1, list,tmp,visited);
                visited[i] = false;
                list.remove(list.size()-1);

            }
        }
    }
}