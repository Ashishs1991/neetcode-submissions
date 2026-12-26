class Node {
    int intersaction;
    long travelTime;

    public Node(int intersaction, long travelTime) {
        this.intersaction = intersaction;
        this.travelTime = travelTime;
    }
}
class Solution {
    public int countPaths(int n, int[][] roads) {

        //src - 0 dst - n-1
        int MOD = 1_000_000_007;

        HashMap<Integer,List<Node>> graph = new HashMap<>();

        for(int[] road : roads) {
            int from = road[0];
            int to = road[1];
            long travelTime = road[2];

            graph.computeIfAbsent(from, k -> new ArrayList<>()).add(new Node(to,travelTime));
            graph.computeIfAbsent(to, k -> new ArrayList<>()).add(new Node(from,travelTime));
        }

        int countOfShortestPaths =0;
        long[] dist = new long[n];
        long[] ways = new long[n];

        Arrays.fill(dist,Long.MAX_VALUE);
        dist[0]=0;
        ways[0]=1;

        PriorityQueue<Node> pq = new PriorityQueue<>((a,b) -> Long.compare(a.travelTime,b.travelTime));
        pq.offer(new Node(0,0));

        while(!pq.isEmpty()) {
            Node node = pq.poll();
            int intersaction = node.intersaction;
            long travelTime = node.travelTime;

            // skip the  outdated ones
            if(travelTime> dist[intersaction]) {
                continue;
            }

            for(Node nei: graph.getOrDefault(intersaction,Collections.emptyList())) {
                int newIntersaction = nei.intersaction;
                long newTraveltime = travelTime + nei.travelTime;

                //found a shorter path
                if(dist[newIntersaction]>newTraveltime) {
                    dist[newIntersaction] = newTraveltime;
                    ways[newIntersaction] = ways[intersaction];
                    pq.offer(new Node(newIntersaction,newTraveltime));
                }else if (dist[newIntersaction]==newTraveltime) { // we got same Travel Time
                    ways[newIntersaction] =  (ways[newIntersaction] + ways[intersaction]) % MOD;

                } 
                
            }
        }

        return (int) ways[n-1];
    }
}
