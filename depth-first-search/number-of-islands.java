class Solution {
    public int numIslands(char[][] grid) {
        int count = 0;

        boolean[][] vis = new boolean[grid.length][grid[0].length];
        for(int i = 0; i < grid.length;i++){
            for(int j = 0; j < grid[0].length; j++){
                if(grid[i][j] == '1' && !vis[i][j]){
                    dfs(grid,vis,i,j);
                    count++;
                }
                
            }
        }

        return count;
        
    }


    public void dfs(char[][] grid,boolean[][] vis , int i, int j ) {

        if(i < 0 || j < 0 || i >= grid.length || j >= grid[0].length){
            return;
        } 
        if (vis[i][j] || grid[i][j] == '0') {
        return;
    }
        vis[i][j] = true; 

        
        dfs(grid,vis,i+1,j);
        dfs(grid,vis,i-1,j);
        dfs(grid,vis,i,j+1);
        dfs(grid,vis,i,j-1);
    }

    // public void bfs(char[][] grid,boolean[][] vis , int i, int j ) {
    //     Queue<int[]> q = new LinkedList<>();
        
    //     q.add(new int[]{i, j});
    //     vis[i][j] = true; 

    //     while(!q.isEmpty()){
    //         int[] front = q.remove();
    //         int first = front[0];
    //         int second = front[1];
    //         int[] dr = {-1, 1, 0, 0};
    //         int[] dc = {0, 0, -1, 1};

    //         int n = grid.length;
    //         int m = grid[0].length;

    //         for (int d = 0; d < 4; d++) {
            
    //             int nr = first + dr[d];
    //             int nc = second + dc[d];

    //             if (nr >= 0 &&  
    //                 nc >= 0 && nc < m) {
                    
    //                 if (grid[nr][nc] == '1' && !vis[nr][nc]) {
    //                     vis[nr][nc] = true;
    //                     q.add(new int[]{nr, nc});
    //                 }
    //             }
    //         }
    //     }   
    // }
}