class Solution {
        public String removeOuterParentheses(String s) {
        int openning  = 0;
        StringBuilder st = new StringBuilder();

        for(int i  = 0; i < s.length(); i++){
            if(s.charAt(i) == '('){
                if(++openning > 1){
                    st.append(s.charAt(i));
                }
            }
            else{
                if(--openning > 0){
                    st.append(s.charAt(i));
                }
            }
        }
        return st.toString();
    }
}