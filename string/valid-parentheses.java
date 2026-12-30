class Solution {
    public boolean isValid(String s) {
        Deque<Character> st = new ArrayDeque<>();

        int i = 0;
        while(i < s.length()){
            char ch = s.charAt(i);

            if(((ch == '(' || ch == '{' )|| ch == '[') || st.isEmpty()){
                st.push(ch);
            }
            else{
                if(ch ==')' && st.peek() == '('){
                    st.pop();
                }else if(ch =='}' && st.peek() == '{'){
                    st.pop();
                }else if(ch ==']' && st.peek() == '['){
                    st.pop();
                }else{
                    return false;
                }
            }
            i++;
        }

        return st.isEmpty();
    }
}