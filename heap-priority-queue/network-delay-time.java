class Solution {
    public class pair{
        int node;
        int time;

        pair(){

        }
        pair(int node, int time){
            this.node = node;
            this.time = time;
        }
    }

    public int networkDelayTime(int[][] times, int n, int k) {
        
        List<List<pair>> adjList = new ArrayList<>();

        for (int i = 0; i <= n; i++) {
            adjList.add(new ArrayList<>());
        }

        for (int i = 0; i < times.length; i++) {
            int u = times[i][0];
            int v = times[i][1];
            int t = times[i][2];
            adjList.get(u).add(new pair(v, t));
        }

        int[] dist = new int[n + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[k] = 0;

        PriorityQueue<pair> pq = new PriorityQueue<>(
            Comparator.comparingInt(a -> a.time)
        );

        pq.add(new pair(k,0));


        while(pq.size()>0){
            pair p = new pair();
            p = pq.poll();
            int node = p.node;
            int time = p.time;

            if (time > dist[node]) {
                continue;
            }

            for(pair edge : adjList.get(node)){
                int nextNode = edge.node;
                int weight = edge.time;


               if (dist[node] + weight < dist[nextNode]) {
                    dist[nextNode] = dist[node] + weight;
                    pq.offer(new pair(nextNode, dist[nextNode]));
                }
            }


        }

        int maxTime = 0;
        for (int i = 1; i <= n; i++) {
            if (dist[i] == Integer.MAX_VALUE) {
                return -1; 
            }
            maxTime = Math.max(maxTime, dist[i]); 
           
        }
 return maxTime;
    }   
}