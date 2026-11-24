import java.util.*;
class Solution {
    public int solution(int[][] info, int n, int m) {
        int answer = Integer.MAX_VALUE;
        
        //dp[i][j] :i개 처리 후 b가 j개 됐을 때 a의 최솟값
        int[][] dp = new int[info.length+1][m];
        
        for(int[] row : dp){
            Arrays.fill(row, Integer.MAX_VALUE);
        }

        dp[0][0] = 0;
        
        for(int i = 1; i<=info.length; i++){
            int a = info[i-1][0];
            int b = info[i-1][1];
            
            for(int j = 0; j<m; j++){
                if(dp[i-1][j]==Integer.MAX_VALUE)continue;
                //a선택
                if(dp[i-1][j] + a < n){
                    dp[i][j] = Math.min(dp[i][j], dp[i-1][j] + a);
                }
                //b선택
                if(j+b <m){
                    dp[i][j+b] = Math.min(dp[i][j+b], dp[i-1][j]);
                }
                
            }
            
        }
        // 모든 물건을 훔친 상태에서 최솟값 찾기
        for(int j = 0; j < m; j++){
            answer = Math.min(answer, dp[info.length][j]);
        }
        return answer == Integer.MAX_VALUE ? -1 : answer;
    }
}