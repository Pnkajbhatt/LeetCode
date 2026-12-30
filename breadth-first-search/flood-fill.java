class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        if(image[sr][sc] == color){
            return image;
        }
        int m = image.length;
        int n = image[0].length;

        color(image,image[sr][sc],color,sr,sc,m,n);
        return image;
    }
    public void color(int[][] arr , int val , int color , int i , int j , int m , int n){
        if(i < 0 || j < 0 || i >= m || j >= n || arr[i][j] != val || arr[i][j] == color){
            return;
        }
        arr[i][j] = color;

        color(arr,val,color,i+1,j,m,n);
        color(arr,val,color,i-1,j,m,n);
        color(arr,val,color,i,j+1,m,n);
        color(arr,val,color,i,j-1,m,n);
    }
}