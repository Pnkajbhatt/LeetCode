class Solution {
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        k = k % n;
        //reverse the array
        reverse(nums,0,n-1);

        // reverse the pivot
        reverse(nums,0,k-1);
        // // reverse the after pivot
        reverse(nums,k,n-1);
         
    }
    public void reverse(int[] nums, int first, int last){
        while(first < last){
            int temp = nums[first];
            nums[first++] = nums[last];
            nums[last--] = temp;
        }
    }
}