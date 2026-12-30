class Solution {
    public int[] searchRange(int[] nums, int target) {
        int[] res  = {-1,-1};

        res[0] = findbound(nums,target,true);
        res[1] = findbound(nums,target,false);

        return res;
    }
    public int findbound(int[] nums,int target,boolean first){
        int left = 0,right = nums.length-1,ans = -1;

        while(left <= right){
            int mid = left + (right - left)/2;
        
            if(nums[mid] == target){
                ans = mid;

                if(first) right = mid-1;
                else left = mid+1;
            }else if(nums[mid] < target){
                left = mid+1;
            }else{
                right = mid - 1;
            }
        }
        return ans;
    }

}