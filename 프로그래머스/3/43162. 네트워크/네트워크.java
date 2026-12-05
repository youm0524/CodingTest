class Solution {
    static int[] parent;
    public int solution(int n, int[][] computers) {
        int answer = 0;
        parent = new int[n];
        //자기 자신의 부모 초기화
        for(int i=0; i<n; i++){
            parent[i] = i;
        }
        
        //연결 찾아서 부모 바꾸기
        for(int i = 0; i<n; i++){
            for(int j = i+1; j<n; j++){
                if(computers[i][j]==1){
                    union(i,j);
                }
            }
        }
        //for(int p : parent)System.out.println(p);
        for(int i = 0; i < n; i++){
            if(parent[i] == i){
                answer++;
            }
        }
        return answer;
    }
    
    public void union(int i, int j){
        int a = find(i);
        int b = find(j);
        if(a!=b){
            parent[b] = parent[a];
        }
    }
    
    public int find(int x){
        if(parent[x]==x){
            return x;
        }else{
            return find(parent[x]);
        }
    }
}