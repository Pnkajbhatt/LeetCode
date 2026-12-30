class Solution {
    public int maxSubArray(int[] nums) {
        int sum = nums[0];
        int max = sum;
        int i = 1;
        while( i < nums.length){        
            sum = Math.max((sum+nums[i]) , nums[i] );

            if(max < sum){
                max = sum;
            }
            i++;
        }

        return max;
    }
}