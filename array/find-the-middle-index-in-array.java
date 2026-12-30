class Solution {
    public int findMiddleIndex(int[] nums) {
        int total = 0;

        for(int i : nums){
            total+=i;
        }

        int leftSide = 0;

        for(int i = 0; i < nums.length ; i++){
            if(leftSide == (total - leftSide - nums[i])){
                return i;
            }

            leftSide +=nums[i];
        }
        return -1;
    }
}