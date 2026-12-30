class Solution {
    List<List<Integer>> result = new ArrayList<>();

    public List<List<Integer>> subsets(int[] nums) {
        List<Integer> arr = new ArrayList<>();
        subs(nums ,0, arr);
        return  result;
    }
    public void subs(int []nums, int i , List<Integer> arr){
        if( i ==  nums.length){
           result.add(new ArrayList<>(arr));
           return;
        }
        subs(nums,i+1,arr);

        arr.add(nums[i]);
        
        subs(nums,i+1,arr);
       arr.remove(arr.size()-1);
    }
    
}