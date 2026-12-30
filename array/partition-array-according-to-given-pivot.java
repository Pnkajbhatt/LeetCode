class Solution {
    public int[] pivotArray(int[] nums, int pivot) {
        int index = 0;
        int[] result = new int[nums.length];

        for(int i: nums){
            if(i < pivot){
                result[index++] = i;
            }
        }

        for(int i: nums){
            if(i == pivot){
                result[index++] = i;
            }
        }

        for(int i: nums){
            if(i > pivot){
                result[index++] = i;
            }
        }

        return result;
    }
}