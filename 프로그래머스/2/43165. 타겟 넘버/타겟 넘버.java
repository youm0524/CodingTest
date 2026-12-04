class Solution {
    static int answer;
    public int solution(int[] numbers, int target) {
        answer = 0;
        dfs(0, numbers, 0,target);
        return answer;
    }
    
    public void dfs(int sum, int[] numbers, int idx, int target){
        //종료 조건
        if(idx == numbers.length){
            if(sum==target){
                answer+=1;
            }   
            return;
        }
        
        dfs(sum+numbers[idx], numbers, idx+1, target);
        dfs(sum-numbers[idx], numbers, idx+1, target);
    }
}