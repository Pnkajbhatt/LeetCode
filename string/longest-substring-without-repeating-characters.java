class Solution {
    public int lengthOfLongestSubstring(String s) {
        int maxlength =0;
        String str = "";
       
        for( int i = 0; i <=s.length()-1;i++){
           char ch =  s.charAt(i);
           if(str.indexOf(ch) != -1){
            str = str.substring(str.indexOf(ch)+1);
           }
            str +=ch;
            maxlength = Math.max(maxlength, str.length());
        }
        return maxlength;
    }
}