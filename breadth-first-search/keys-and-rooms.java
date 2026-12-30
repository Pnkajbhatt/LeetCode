class Solution {
    boolean[] vis; 
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int n = rooms.size();
        vis = new boolean[n];

        dfs(rooms,0);


        for(boolean a : vis){
            if(!a){
                return false;
            }
        }

        return true;
    }

    public void dfs(List<List<Integer>> rooms ,int i) {
        vis[i] = true;
         
        int n = rooms.size();

        for(int room : rooms.get(i)){
            if(!vis[room]){
                dfs(rooms,room);
            }
        }
        
    }
}