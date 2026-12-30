class Solution {
    public int[] findDiagonalOrder(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;
        int[] result = new int[m*n];
        int index = 0;
        Map<Integer,List<Integer>> map = new LinkedHashMap<>();


        for(int i = 0 ; i < m;i++){
            for(int j = 0; j < n ; j++){
               int key = i+j;
               map.computeIfAbsent(key ,k -> new ArrayList<>()).add(mat[i][j]);
            }
        }

       
        System.out.println(map);



         for (Map.Entry<Integer, List<Integer>> entry : map.entrySet()) {

            List<Integer> list = entry.getValue();

            if (entry.getKey() % 2 == 0) {
                Collections.reverse(list);
            }

            for (int num : list) {
                result[index++] = num;
            }
        }


        return result;
    }



}