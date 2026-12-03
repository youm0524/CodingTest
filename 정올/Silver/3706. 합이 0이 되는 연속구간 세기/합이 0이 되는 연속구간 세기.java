import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in)
        );

        int n = Integer.parseInt(br.readLine());

        int[] arr = new int[n];

        StringTokenizer st = new StringTokenizer(br.readLine());

        for(int i = 0; i < n; i++){
            arr[i] = Integer.parseInt(st.nextToken());
        }

        long answer = 0;

        // 여기부터 풀이 작성
        long[] prefix = new long[n];
        prefix[0] = arr[0];
        for(int i = 1; i<n; i++){
            prefix[i] = prefix[i-1] + arr[i];
        }

        HashMap<Long, Integer> map = new HashMap<>();
        map.put(0L,1);

        for(long pre : prefix){
            answer += map.getOrDefault(pre, 0);
            map.put(pre,map.getOrDefault(pre,0)+1);
        }


        System.out.println(answer);
    }
}