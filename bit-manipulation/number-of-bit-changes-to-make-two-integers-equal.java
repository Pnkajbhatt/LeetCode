class Solution {
    public int minChanges(int n, int k) {
        String binN = Integer.toBinaryString(n);
        String bink = Integer.toBinaryString(k);
        int count=0;


     int maxLen = Math.max(binN.length(), bink.length());
     binN = String.format("%" + maxLen + "s", binN).replace(' ', '0');
     bink = String.format("%" + maxLen + "s", bink).replace(' ', '0');


        for(int i=0;i<maxLen;i++){
           if(binN.charAt(i) != bink.charAt(i)){
            if(binN.charAt(i)=='0'){
                return -1;
            }
            count++;
           }
        }
        return count;
    }
}