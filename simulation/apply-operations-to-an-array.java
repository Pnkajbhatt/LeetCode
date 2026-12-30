class Solution {
    public int[] applyOperations(int[] nums) {
        int i = 0;
        while(i < nums.length-1){
            if(nums[i] == nums[i+1]){
                nums[i] = nums[i] * 2;
                nums[i+1] = 0;
            }
            i++;
        }

        int[] result = new int[nums.length];

        int first = 0;
        int last = nums.length-1;

        for(int k : nums){
            if(k == 0){
                result[last--] = 0;
            }
            else{
                result[first++] = k;
            }
        }

        return result;
    }
}