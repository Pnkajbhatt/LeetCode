class NumArray {
    private int[] prefixSums;

    public NumArray(int[] nums) {
        prefixSums = new int[nums.length];
        prefixSums[0] = nums[0];
        for(int i = 1 ; i < nums.length ; i++){
            prefixSums[i] = prefixSums[i-1] + nums[i];
        }
    }
    
    public int sumRange(int left, int right) {
        if(left == 0 ){
            return prefixSums[right];
        }
        return prefixSums[right] - prefixSums[left-1];
    }
}

/**
 * Your NumArray object will be instantiated and called as such:
 * NumArray obj = new NumArray(nums);
 * int param_1 = obj.sumRange(left,right);
 */