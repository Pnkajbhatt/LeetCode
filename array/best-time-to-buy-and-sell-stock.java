class Solution {
    public int maxProfit(int[] prices) {
        int minCurr = Integer.MAX_VALUE; 
        int maxProfit = 0;

        for(int i: prices){
            if(i < minCurr){
                minCurr = i;
            }
            
            maxProfit = Math.max(maxProfit,(i-minCurr));
        }
        return maxProfit;
    }
}