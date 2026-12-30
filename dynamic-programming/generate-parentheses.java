class Solution {
    List<String> res = new ArrayList<>();
    public void f(String s,int O,int C , int n){
        if(s.length() == 2*n){
            res.add(s);
            return;
        }
        if(O < n ){
            f(s+"(",O+1,C,n);
        }
        if(C < O){
            f(s+")",O,C+1,n);
        }
    }
    public List<String> generateParenthesis(int n) {
        f("",0,0,n);
        return res;
    }
}