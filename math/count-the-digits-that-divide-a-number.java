class Solution {
    public int countDigits(int num) {
        int count = 0;
        int fakeNum = num;
        int i = 0;
        while(num > 0){
            i = num % 10;
            if( fakeNum % i == 0){
                count++;
            }
            num = num/10;
        }
        return count;
    }
}