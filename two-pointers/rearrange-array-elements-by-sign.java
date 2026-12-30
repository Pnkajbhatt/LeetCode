class Solution {
    public int[] rearrangeArray(int[] arr) {
        int[] result = new int[arr.length];
        int left = 0;
        int right = 1;

        for(int num : arr ){
            if(num > 0){
                result[left] = num;
                left+=2;
            }else{
                result[right] = num;
                right+=2;
            }
        }

        return result;
    }
}