class Solution {
    public int searchInsert(int[] nums, int target) {
        int left = 0;
        int right = nums.length-1;

        int result = 0;

        if(target < nums[left]) return 0;
           
        else if(target > nums[right])return nums.length;
            
        else{
            while(left < right){
                int mid = left +(right-left)/2;
                
                if(nums[mid] == target){
                    return mid;
                }
                else if(nums[mid] < target){
                    left = mid+1;
                    result =mid+1;
                }else{
                    right = mid;
                    result = mid;
                }
            }
           
            
        }

        return result;
    }
}