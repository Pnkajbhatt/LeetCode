class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;

        int add = n*(n+1)/2;

        for(int num : nums){
            add-=num;
        }

        return add;
    }
}