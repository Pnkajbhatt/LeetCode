class Solution {
    public static int[] runningSum(int[] nums) {
        int[] arr = new int[nums.length];
        arr[0] = nums[0];
        sumOfArray(nums,1,arr);
        return arr;
    }
    public static void sumOfArray(int[] nums, int i ,int [] arr){
        if(i == nums.length){
            return ;
        }

        arr[i] = arr[i-1]+nums[i];
        sumOfArray(nums,i+1,arr);
    }
}