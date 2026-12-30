class Solution {
    public boolean isPalindrome(int x) {
        if(x < 0){
            return false;
        }
        int newd = 0;
        int old = x;
        while(old != 0){
            int dig = old % 10;
            newd = (newd * 10 )+ dig;
            old/=10;
        }
        return newd == x;

    }
}