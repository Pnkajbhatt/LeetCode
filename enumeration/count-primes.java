class Solution {
    public int countPrimes(int n) {
        boolean[] isprime = new boolean[n+1];
        Arrays.fill(isprime,true);
        

        for(int i = 2; i * i < n ;i++){
            if(isprime[i] == true){

            
            for(int j = i*2 ; j < n; j = j+i){
                if(isprime[j] == true){
                    isprime[j] = false;
                }
            }
            }
        }
        int count = 0;
        for(int i = 2 ;i < n; i++){
            if(isprime[i] == true){
                count++;
            }
        }

        return count;
        
    }
}