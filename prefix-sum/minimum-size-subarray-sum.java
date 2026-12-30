class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int left = 0 ; 
        int ans = 0; 
        int length = Integer.MAX_VALUE;
        for(int i = 0 ; i < nums.length; i++){
            ans += nums[i];
            while(ans >= target){
                length = Math.min(length , i-left+1);
                ans-=nums[left];
                left++;
            } 
            

        }
        return (length == Integer.MAX_VALUE)?0 : length;
    }
}