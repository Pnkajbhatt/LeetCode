class Solution {
    public int maximumWealth(int[][] accounts) {
        int max = 0; 

        for(int[] i : accounts){
            int current = 0; 
            for(int j : i){
                current+=j;
            }
            max = Math.max(max,current);
        }

        return max;
    }
}