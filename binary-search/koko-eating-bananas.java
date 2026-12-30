class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int max = Integer.MIN_VALUE;

        for (int i : piles) {
            if (i > max) {
                max = i;
            }
        }


        int l = 1;
        int r = max;

        while(l <= r){
            int mid = l +(r-l)/2;

            long totalHours = 0;
            
            for(int pile : piles){
                totalHours += (pile + (long) mid - 1) / mid;
            }

            if(totalHours <= h){
                r = mid-1;
            }else{
                l = mid+1;
            }
        }

        return l;
    }
}