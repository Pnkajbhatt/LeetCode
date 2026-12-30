class Solution {
    public int kthSmallest(int[][] matrix, int k) {
        PriorityQueue<Integer> q = new PriorityQueue<>(Collections.reverseOrder());

        for(int[] i : matrix){
            for(int j: i){
                q.add(j);
                if(q.size() > k){
                    q.poll();
                }
            }
        }

        return q.poll();
    }
}