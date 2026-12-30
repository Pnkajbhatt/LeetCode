class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> list = new ArrayList<>();

        for(int i = 0; i < numRows; i++){
            List<Integer> curr = new ArrayList<>();

            if(i == 0){
                curr.add(1);
                list.add(curr);
                continue;
            }
        
            List<Integer> prev = list.get(i-1);
            curr.add(1);
            
            for(int j = 1;j<prev.size();j++){
                curr.add(prev.get(j-1)+prev.get(j));
            }

            curr.add(1);
            list.add(curr);
        }

        return list;
    }
}