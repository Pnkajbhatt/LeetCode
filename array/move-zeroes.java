class Solution {
    public void moveZeroes(int[] nums) {
        int i = 0;
        int j = 0;
        while(i < nums.length-1){
            if(nums[i] != 0 && i+1 < nums.length-1){
                i++;
            }
            j = i;
            while(nums[j] == 0 && j < nums.length-1){
                j = j+1;
            }
            int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp; 
            i++;

        }
    }
}