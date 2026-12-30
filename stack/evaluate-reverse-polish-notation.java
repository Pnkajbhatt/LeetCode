class Solution {
    public int evalRPN(String[] tokens) {
        Deque<Integer> s = new ArrayDeque<>();
    
        int ans = 0;
        for(int i = 0; i < tokens.length;i++){
            if(tokens[i].equals("+") || tokens[i].equals("-")  || tokens[i].equals("*")  || tokens[i].equals("/")  ){
                int first = s.pop();
                int second = s.pop();
                
                if(tokens[i].equals("+")){
                    
                    s.push(second + first );
                }
                else if(tokens[i].equals("-")){
                    
                    s.push(second - first);
                }
                else if(tokens[i].equals("*")){
                    
                    s.push(second * first );
                }else if(tokens[i].equals("/")){
                    
                    s.push(second / first );
                }
            }else{
                s.push(Integer.parseInt(tokens[i]));
            }
        }
        
        return s.pop();
    }
}