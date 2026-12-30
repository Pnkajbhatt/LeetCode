class Solution {
    public int diagonalSum(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;

        int primarydia = 0;
        int i =0;
        int j = 0;
        while(i < m && j < n){
            primarydia+=mat[i][j];
            i++;
            j++;
        }



        i = 0;
        j =  n-1;
        int secondarydia = 0;
        while(i < m && j >= 0){
            secondarydia+=mat[i][j];
            i++;
            j--;
        }
        if(m % 2 != 0){
            int ans = m/2;
            return (primarydia + secondarydia) - mat[ans][ans];
        }

        return primarydia + secondarydia;
    }
}