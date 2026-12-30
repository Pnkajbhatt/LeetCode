class Solution {
    public int[] sortArrayByParity(int[] nums) {
        int left = 0;
        int right = nums.length-1;
        int[] arr = new int[nums.length];
        if(left == right){
            return nums;
        }
        while(left <= right){
            if(nums[left] % 2 != 0 && nums[right] % 2 == 0 ){
               arr[left] = nums[right];
               arr[right] = nums[left];

               left++;
               right--;
            }
            else if(nums[left] % 2 == 0){
                arr[left] = nums[left++];
            }
            else if(nums[right] % 2 != 0){
               arr[right] = nums[right--];
            }
        }

        return arr;
    }
}