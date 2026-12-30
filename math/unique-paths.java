class Solution {
    public int uniquePaths(int m, int n) {
        int[][] memo = new int[m][n];
        for (int i = 0; i < m; i++) {
            Arrays.fill(memo[i], -1);
        }
        return getpath(0,0,m,n,memo);

    }
    public int getpath(int CR,int CC,Integer m , Integer n , int[][] memo){
        if(CR == m-1 && CC == n-1){
            return 1;
        }
        if(CR >= m || CC >= n){
            return 0;
        }
        if(memo[CR][CC] != -1) return memo[CR][CC];
        int down  = getpath(CR+1 , CC , m , n,memo);
        int right = getpath(CR , CC + 1 , m , n,memo);
        return memo[CR][CC] =  down+right;
    }
}