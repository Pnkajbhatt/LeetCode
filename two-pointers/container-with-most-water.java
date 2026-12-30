class Solution {
    public int maxArea(int[] height) {
       int left = 0;
       int right = height.length-1;
       int max = Integer.MIN_VALUE;
       while(left < right){
        if(height[left] < height[right]){
            max = Math.max(max,Math.min(height[left],height[right]) * (right - left));
            left++;
        }
        else if(height[left] >= height[right]){
            max = Math.max(max,Math.min(height[left],height[right])* (right - left));
            right--;
        }
           
       } 
       return max;
    }
}