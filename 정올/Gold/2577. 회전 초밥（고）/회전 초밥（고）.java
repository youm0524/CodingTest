
import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in)
        );

        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken()); // 접시 개수
        int d = Integer.parseInt(st.nextToken()); // 초밥 종류 수
        int k = Integer.parseInt(st.nextToken()); // 연속해서 먹는 접시 수
        int c = Integer.parseInt(st.nextToken()); // 쿠폰 초밥 번호

        int[] arr = new int[n];

        for(int i = 0; i < n; i++){
            arr[i] = Integer.parseInt(br.readLine());
        }
        int len = n+k-1;
        int[] nums = new int[len];
        for(int i = 0; i<n; i++){
            nums[i] = arr[i];
        }
        for(int i = n; i<len; i++){
            nums[i] = arr[i-n];
        }
        int answer = 0;

        // 여기부터 풀이 작성
        int[] cnt = new int[d+1];

        int left = 0;
        int right = k-1;
        int kind = 0;
        //초기 윈도우
        for(int i = 0; i<k; i++){
            if(cnt[nums[i]]==0){
                kind++;
            }
            cnt[nums[i]]++;
        }

        while(right<len){
            // 현재 윈도우의 종류 수 + 쿠폰 확인
            if(cnt[c] == 0){
                answer = Math.max(answer, kind + 1);
            }else{
                answer = Math.max(answer, kind);
            }
            // 마지막 윈도우라면 종료
            if(right == len - 1) break;

            //left하나 올리기, 제거해주기, 제거 후 0이면 종류 1개 다운
            cnt[nums[left]]--;
            if(cnt[nums[left]]==0)kind--;
            left++;

            //right로는 초밥 추가
            right++;
            if(cnt[nums[right]]==0){
                kind++;
            }
            cnt[nums[right]]++;
        }


        System.out.println(answer);
    }
}