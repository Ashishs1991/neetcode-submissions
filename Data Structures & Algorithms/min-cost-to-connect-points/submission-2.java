class Solution {
    public int minCostConnectPoints(int[][] points) {
        int N = points.length;
        
        Map<Integer,List<int[]>> adj = new HashMap<>();

        //create adjacencey list to and from 

        for(int i=0;i<N;i++) {
            //from
            int x1 = points[i][0];
            int y1 = points[i][1];

            //To
            for(int j=i+1;j<N;j++) {
                int x2 = points[j][0];
                int y2 = points[j][1];

                int dist = Math.abs(x1-x2) + Math.abs(y1-y2);

                adj.putIfAbsent(i,new ArrayList<>());
                adj.putIfAbsent(j,new ArrayList<>());
                adj.get(i).add(new int[]{j,dist});
                adj.get(j).add(new int[]{i,dist});
            }
        }

        int res=0;

        Set<Integer> visit = new HashSet<>();
        PriorityQueue<int[]> minH = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        minH.offer(new int[]{0,0});
        while(visit.size()<N) {
            int[] curr = minH.poll();
            int cost = curr[0];
            int i = curr[1];

            if(visit.contains(i)) continue;

            res+= cost;
            visit.add(i);

            // why we have done this so there might be an index where we have no path to
            for(int[] nei: adj.getOrDefault(i, Collections.emptyList())) {
                int neiCost = nei[1];
                int neiIndex = nei[0];

                if(!visit.contains(neiIndex)) {
                    minH.offer(new int[]{neiCost,neiIndex});
                }
            }
        }       
        
        
        
        
        return res;
    }
}
