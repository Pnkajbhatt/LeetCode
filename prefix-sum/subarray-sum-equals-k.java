class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();
        map.put(0, 1); 
        
        int count = 0;
        int prefixSum = 0;


        for(int j = 0; j < nums.length; j++){
            prefixSum += nums[j];
            
            if (map.containsKey(prefixSum - k)) {
            count += map.get(prefixSum - k);
            }

            map.put(prefixSum, map.getOrDefault(prefixSum, 0) + 1);
        }
        return count;
    }
}