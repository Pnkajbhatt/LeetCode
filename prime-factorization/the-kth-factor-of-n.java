class Solution {
    public int kthFactor(int n, int k) {
        int count = 0;
        if(k == 1){
            return 1;
        }
        int res = 0;
        for(int i = 1 ; i <= n ;i++){
            if(n % i == 0){
                count++;
            }
            if(count == k){
                res = i;
                break;
            }
        }
        if(k > count){
            return -1;
        }
        return res;
    }
}