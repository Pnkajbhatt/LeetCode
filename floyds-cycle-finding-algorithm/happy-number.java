class Solution {
    public boolean isHappy(int n) {
        HashSet<Integer> s = new HashSet<>();
        
        int k = 0;

        while(n != 1){
            int num =  0;
            while(n != 0){
                k = n% 10;
                num += k*k;
                n = n/10;
            }

            if(s.contains(num)){
                return false;
            }else{
                s.add(num);
            }
            n = num;
        }
        
        return true;
    }
}