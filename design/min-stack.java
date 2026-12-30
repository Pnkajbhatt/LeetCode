class MinStack {
    Deque<Integer> stack;
    Deque<Integer> aux;
    public MinStack() {
        stack = new ArrayDeque<>();
        aux = new ArrayDeque<>();
    }
    
    public void push(int value) {
        if(stack.isEmpty() && aux.isEmpty()){
            aux.push(value);
            stack.push(value);
        }else{
            if(value <= aux.peek()){
                aux.push(value);
            }
            stack.push(value);
        }
    }
    
    public void pop() {
        if(stack.peek().equals( aux.peek())){
            aux.pop();
        }
        stack.pop();
    }
    
    public int top() {
       return stack.peek();
    }
    
    public int getMin() {
        return aux.peek();
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */