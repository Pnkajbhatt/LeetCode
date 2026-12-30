class Solution {
    public int[][] flipAndInvertImage(int[][] image) {
        for (int[] row : image) {
            int left = 0, right = row.length - 1;
            while (left <= right) {
                int temp = row[left] ^ 1;
                row[left] = row[right] ^ 1;
                row[right] = temp;
                left++;
                right--;
            }
        }
        //Inverse:

        // for(int i = 0; i < m; i++){
        //     for(int j = 0 ; j < n ; j++){
        //         if(image[i][j] == 1){
        //             image[i][j] = 0;
        //         }else{
        //             image[i][j] = 1;
        //         }
        //     }
        // }

        return image;
    }
}