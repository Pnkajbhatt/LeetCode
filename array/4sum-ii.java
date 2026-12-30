class Solution {
    public int fourSumCount(int[] nums1, int[] nums2, int[] nums3, int[] nums4) {
        HashMap<Integer,Integer> map = new HashMap<>();
        

        for(int i = 0; i < nums1.length; i++){
            for(int j = 0; j < nums1.length; j++){
                map.put(nums1[i] + nums2[j],map.getOrDefault(nums1[i] + nums2[j],0) + 1);
            }
        }
        
        int count =0 ;

        for(int k = 0; k < nums1.length ;k++){
            for(int l = 0; l < nums1.length;l++ ){
                int sum = -(nums3[k]+nums4[l] );
                count += map.getOrDefault(sum, 0);
            }
        }

        return count;
    }
}