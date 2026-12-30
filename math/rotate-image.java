class Solution {
    public void rotate(int[][] matrix) {
        //transpose

        for(int i = 0; i < matrix.length; i++){
            for(int j = 0; j < matrix[0].length; j++){
                if(j > i){
                    int temp = matrix[j][i];
                    matrix[j][i] = matrix[i][j];
                    matrix[i][j] = temp;
                }
            }
        }
    
        for(int i = 0; i < matrix.length; i++){
            int f = 0;
            int l = matrix[0].length -1 ;

            while(f < l ){
                int temp = matrix[i][l];
                matrix[i][l] = matrix[i][f];
                matrix[i][f] = temp;
                f++;
                l--;

            }
            
        }


    }
}