class Solution {
    static char[] arr = {'A','E','I','O','U'};
    static int answer;
    static int cnt;
    public int solution(String word) {
        answer = 0;
        dfs("",word);
        return answer-1;
    }
    public void dfs(String s, String word){
        cnt++;
        //종료 조건
        if(s.equals(word)){
            answer = cnt;
            return;
        }
        //길이가 5일때
        if(s.length()==5){
            return;
        }
        for(int i = 0; i<5; i++){
            dfs(s+arr[i],word);
        }
    }
}