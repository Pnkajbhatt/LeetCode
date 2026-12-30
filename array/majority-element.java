class Solution {
    public int majorityElement(int[] arr) {
        int count = 0;
        int number = 0;

        for(int i = 0 ; i < arr.length ; i++){
            if(count == 0 && arr[i] != number){
                number = arr[i];
                count++;
            }
            else if (arr[i] != number){
                count--;
            }
            else if(arr[i] == number){
                count++;
            }
        }

        return number;
    }
}