class Solution {
    public String reverseWords(String s) {
        String[] tokens = s.split(" ");
        Deque<String> stack = new ArrayDeque<>();

        for( String token : tokens ){
            if(!token.equals("")){
                stack.push(token);
                
            }
            
        }
        
        StringBuilder sb = new StringBuilder();
        while(!stack.isEmpty()){
            sb.append(" "+stack.pop());
        }

       return sb.toString().trim();
    }
}