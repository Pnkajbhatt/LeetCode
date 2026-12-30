class Solution {
    public int[] nextGreaterElements(int[] nums) {
        Deque<Integer> s = new ArrayDeque<>();
        int[] l = new int[nums.length];
        for(int i = nums.length-1; i >= 0; i--){
            s.push(nums[i]);
        }

        for(int i = nums.length-1; i >= 0 ; i--){
            while(!s.isEmpty() && nums[i] >= s.peek()){
                s.pop();
            }
            if(s.isEmpty()){
                l[i] = -1;
            }else{
                l[i] = s.peek();
            }
            s.push(nums[i]); 
        }
        return l;
    }
}