class Solution {
    public String simplifyPath(String path) {
        String[] tokens = path.split("/");
        Deque<String> stack = new ArrayDeque<>();

        for(String token : tokens){
            if(token.isEmpty() || token.equals(".")){
                continue;
            }else if(token.equals("..")){
                if(!stack.isEmpty()){
                    stack.pop();
                }
            }else{
                stack.push(token);
            }
        }
        if (stack.isEmpty()) return "/";
        
        StringBuilder sb = new StringBuilder();
        while (!stack.isEmpty()) {
            sb.insert(0, "/" + stack.pop());
        }
        return sb.toString();
    }
}