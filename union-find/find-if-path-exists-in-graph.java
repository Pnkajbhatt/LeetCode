class Solution {
    boolean[] vis;
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        ArrayList<ArrayList<Integer>> adjList = new ArrayList<>();
        vis = new boolean[n];

        for(int i = 0; i < n; i++){
            adjList.add(new ArrayList<>());
        }

        for(int[] edge: edges){
            int u = edge[0];
            int v = edge[1];

            adjList.get(u).add(v);
            adjList.get(v).add(u);
        }


        dfs(adjList , source);


        return vis[destination];
    }

    public void dfs( ArrayList<ArrayList<Integer>> adjList, int i){
        vis[i] = true;

        for(int n : adjList.get(i)){
            if(!vis[n]){
               dfs(adjList , n);
            }
        }
    }
}