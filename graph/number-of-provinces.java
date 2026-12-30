class Solution {
    boolean[] vis ;
    public int findCircleNum(int[][] adj) {
        int n = adj.length;
        vis = new boolean[n];
        int count = 0;

        for(int i = 0; i < n ; i++){
            for(int j = 0; j < n; j++){
                if(!vis[i]){
                    count++;
                    dfs(adj,i);
                }
            }
        }
        return count;
    }

    public void dfs(int[][] adj , int i){
        int n = adj.length;
        vis[i] = true;

        for(int j = 0; j < n ;j++){
            if(i != j && adj[i][j] == 1){
                if(!vis[j]){
                    dfs(adj,j);
                }
            }
        }
    }
}