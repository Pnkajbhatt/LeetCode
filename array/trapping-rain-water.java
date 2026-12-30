class Solution {
    public int trap(int[] height) {
        int[] leftmax = new int[height.length];
        int[] rightmax = new int[height.length];
        leftmax[0] = height[0];
        rightmax[height.length-1] = height[height.length-1];

        
        int left = 1;
        int right = height.length-2;


        int result = 0;
        while(left < height.length){
            leftmax[left] = Math.max(leftmax[left-1],height[left]);
            rightmax[right] = Math.max(rightmax[right+1],height[right]);
            left++;
            right--;
        }

        for(int i = 0 ; i < height.length;i++){
            result += Math.min(leftmax[i], rightmax[i]) - height[i];
        }

        return result;
    }
}