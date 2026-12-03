

import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in)
        );

        int n = Integer.parseInt(br.readLine());
        int[] arr = new int[n];

        String s = br.readLine();

        for(int i = 0; i < n; i++){
            arr[i] = s.charAt(i) - '0';
        }

        long answer = 0;

        long[] prefix = new long[n + 1];

        for(int i = 1; i <= n; i++){
            prefix[i] = prefix[i - 1] + arr[i - 1];
        }

        HashMap<Long, Integer> map = new HashMap<>();

        map.put(0L, 1);

        for(int i = 1; i <= n; i++){
            long key = prefix[i] - i;

            // 이전에 같은 key가 등장한 횟수만큼 answer 증가
            answer+= map.getOrDefault(key,0);

            // map에 key의 등장 횟수 증가
            map.put(key, map.getOrDefault(key,0)+1);
        }


        System.out.println(answer);
    }
}