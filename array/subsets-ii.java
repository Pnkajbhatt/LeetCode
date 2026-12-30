class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();

        bracktrack(nums, 0,new ArrayList<Integer>() ,result);
        return result;
    }
    private void bracktrack( int[] nums , int start , List<Integer> current , List<List<Integer>> result){
            result.add(new ArrayList<>(current));
            
        for(int i  = start ; i < nums.length; i++){
            if( i > start && nums[i] == nums[i-1]){
                continue;
            }
            current.add(nums[i]);

            bracktrack(nums,i+1,current,result);

            current.remove(current.size() - 1);

        }
    }
}