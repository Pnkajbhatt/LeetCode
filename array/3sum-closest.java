class Solution {
    public int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums);
        int closest = 1 << 30;

        for(int i = 0; i < nums.length-1; i++){
 

            int left = i+1;
            int right = nums.length-1;

            while(left < right){
                int currentsum = nums[i] + nums[left] + nums[right];

                if (currentsum == target) {
                    return currentsum;
                }

                if(Math.abs(currentsum - target) < Math.abs(closest - target)){
                    closest = currentsum;
                }
                
                if(currentsum > target){
                   --right;
                }else{
                   ++left;
                }
                
            }
        }

        return closest;
    }
}