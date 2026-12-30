class Solution {
    List<List<Integer>> result ;
    public List<List<Integer>> combine(int n, int k) {
        result = new ArrayList<>();
        List<Integer> arr = new ArrayList<>();
        solve(n,1,arr,k);
        return result;
    }

    public void solve(int n, int i, List<Integer> arr,int k){
        
        if(arr.size() == k){
            result.add(new ArrayList<>(arr));
            return;
        }
        if (i > n) {
            return;
        }

        solve(n,i+1,arr,k);

        arr.add(i);
        solve(n,i+1,arr,k);
        arr.remove(arr.size()-1);
    }
}