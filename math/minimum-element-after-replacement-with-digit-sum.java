class Solution {
    public int minElement(int[] nums) {
    int s = 0; 
    int min = Integer.MAX_VALUE;
    for(int i = 0 ; i < nums.length ; i ++){
        s = 0;
        s = sumFun(nums[i]);
        min = Math.min(min,s);
    }
    return min;
    }

    private int sumFun(int n ){
        int tot= 0;
        while(n != 0){
            tot +=  n%10;
            n = n/10;
        }
        return tot;
    }
}