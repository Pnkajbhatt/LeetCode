class Solution {
    public int[] findMissingAndRepeatedValues(int[][] grid) {
        int n = grid.length;
        int N = n*n;
        int [] fre = new int[N+1];
        int dou = -1,mis = -1;

        for(int i = 0 ; i < n; i++){
            for(int j = 0 ; j < n; j++){
                fre[grid[i][j]]++;
            }
        }

        for(int i = 0 ;i< fre.length; i++){
            if(fre[i] == 2){
                dou = i;
            }
            else if(fre[i] == 0){
                mis = i; 
            }
        }
        return new int[]{dou,mis};

    }
}