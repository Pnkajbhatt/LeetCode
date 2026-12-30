class Solution {



    //extraSpace is using
    // public int[][] modifiedMatrix(int[][] matrix) {
    //     int m = matrix.length;
    //     int n = matrix[0].length;
    //     int[] arr = new int[n];

    //     for(int i = 0; i < m; i++){
    //         for(int j = 0; j < n ; j++){
    //             if(arr[j] < matrix[i][j]){
    //                 arr[j] = matrix[i][j];
    //             }
    //         }
    //     }



    //     for(int i = 0; i < m; i++){
    //         for(int j = 0; j < n ; j++){
    //             if(matrix[i][j] == -1){
    //                matrix[i][j] =  arr[j];
    //             }
    //         }
    //     }


    //     return matrix;
    // }


//with no extra space

    public int[][] modifiedMatrix(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        

        for(int col = 0; col <n ; col++ ){
            int max = -1;

            for(int row = 0; row < m; row++){
                if(matrix[row][col] > max ){
                    max = matrix[row][col];
                }
            }

            for(int row = 0; row < m; row++){
                if(matrix[row][col] == 0-1 ){
                    matrix[row][col] = max;
                }
            }


        }

        return matrix;
    }
}