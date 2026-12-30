class Solution {
    Integer[] dp;
    public int rob(int[] nums) {
        dp = new Integer[nums.length+1];
        return solve(nums,nums.length-1);
    }
    public int solve(int[] nums,int n) {
        if(n < 0){
            return 0;
        }
        if(n == 0) return nums[n];

        if(dp[n] != null) return dp[n];

        int take =  nums[n] + solve(nums,n-2);
        int notTake = solve(nums,n-1);

        return dp[n] = Math.max(take,notTake);
    }
}