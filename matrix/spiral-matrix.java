class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> list =new ArrayList<>();

        int top = 0;
        int first = 0;
        int bottom = matrix.length-1;
        int last = matrix[0].length-1;

        while(first <= last && top <= bottom){

        for(int i = first; i <= last; i++){
            list.add(matrix[top][i]);

        }
        top++;

        for(int i = top; i <= bottom; i++){
            list.add(matrix[i][last]);
        }
        last--;
        if(top <= bottom){
        for(int i = last; i >= first; i--){
            list.add(matrix[bottom][i]);
        }
        bottom--;
        }
        

        if(first <= last){
            for(int i = bottom; i >= top; i--){
                list.add(matrix[i][first]);
            }
            first++;   
            } 
        }
         
        return list;

    }
}