class Solution {
    public int minMoves(int[] nums) {
        int min = nums[0];
        for(int num:nums){
            if(num < min){
                min = num;
            }
        }
        int diff = 0;
        for(int num :nums){
            diff +=num-min;
        }

        return diff;
    }
}