class Solution {
    public boolean isBipartite(int[][] graph) {
        int n = graph.length;
        
        int[] vis = new int[n];
        Arrays.fill(vis,-1);
        for(int i = 0; i < n; i++){
            if (vis[i] == -1) {
                if (!dfs(graph, i,1, vis)) {
                    return false;
                }
            }
        }

        return true;

    }

    public boolean dfs(int[][] graph,int i ,int p, int[] vis){
        vis[i] = 1-p;
        
        for(int f : graph[i]){
            if(vis[f] == -1){
               if(!dfs(graph,f,vis[i],vis)){
                return false;
               }
            }else{
                if(vis[f] == vis[i]){
                    return false;
                }
            }
        }

        return true;
    }



    // public boolean bfs(int[][] graph,int i, int[] vis) {
    //     Queue<Integer> q = new LinkedList<>();

    //     q.add(i);
    //     vis[i] = 0;
    //     while(!q.isEmpty()){
    //         int front = q.remove();
    //         int color = vis[front];
    //         for(int j = 0; j < graph[front].length; j++ ){
    //             if(vis[graph[front][j]] == -1){
    //                 vis[graph[front][j]]  = 1-color;
    //                 q.add(graph[front][j]);
    //             }else{
    //                 if(vis[graph[front][j]] == vis[front]){
    //                 return false;
    //                 }
    //             }
    //         }
    //     }

    //     return true;
    // }
}