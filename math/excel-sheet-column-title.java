class Solution {
    public String convertToTitle(int columnNumber) {
        int n = columnNumber;
        StringBuilder sb = new StringBuilder();

        while(n > 0){
            n--;
            char alphabet = (char) ('A' + n % 26);
            sb.insert(0, alphabet);
            n/=26;
        }

        return sb.toString();
    }
}