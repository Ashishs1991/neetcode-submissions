class Node {
    int city;
    int toll;
    int discountsRemaining;

    //this is for Graph creation
    Node(int city,int toll) {
        this.city = city;
        this.toll = toll;
    }

    //this is for Priority Queue since we will be making a heap 
    Node(int city,int toll,int discountsRemaining) {
        this.city = city;
        this.toll = toll;
        this.discountsRemaining=discountsRemaining;
    }
}
class Solution {
    public int minimumCost(int n, int[][] highways, int discounts) {
        //weithed graoh this is Dijkstra problem

        /*
        We can get the lowest toll path from all the paths to go from 
        0-n-1 and than use the coupons at the end to discount for final amount
        **/


        Map<Integer,List<Node>> graph = new HashMap<>();

        //build the graph 

        for(int[] high: highways) {
            int from = high[0];
            int to = high[1];
            int toll = high[2];
            graph.computeIfAbsent(from, k -> new ArrayList<>()).add(new Node(to, toll));
            graph.computeIfAbsent(to, k -> new ArrayList<>()).add(new Node(from, toll));
        }
        //[0 -> (1,6),(3,20)]

        // we should use PriorityQueue so that we can get the cheapest toll to that location
        //we should also add a vist array which will be integer and default it but -1 if we visted 
        //suppose we have visited 2 -> toll used 10 so we will add it and we can have a check
        // if already visit[2] !=-1 skip else to go

        int[][] dist = new int[n][discounts + 1];

        for (int[] row : dist) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }

        PriorityQueue<Node> pq = new PriorityQueue<>((a,b) -> Integer.compare(a.toll,b.toll));

        //fill up dist initial value and pq  initial value
        dist[0][discounts] = 0;
        pq.offer(new Node(0,0,discounts));

        while(!pq.isEmpty()) {
            Node node = pq.poll();
            int city = node.city;
            int cost = node.toll;
            int discountsRemaining = node.discountsRemaining;

            //if expensive otr outdated
            if(cost>dist[city][discountsRemaining]) {
                continue;
            }

            //destination reached
            if(city==n-1) {
                return cost;
            }

            for(Node nei: graph.getOrDefault(city,Collections.emptyList())) {

                int nextCity = nei.city;
                int toll = nei.toll;

                //choice One Dont use discount
                int totalCost = cost+toll;

                if(totalCost<dist[nextCity][discountsRemaining]) {
                    dist[nextCity][discountsRemaining] = totalCost;

                    pq.offer(new Node(
                        nextCity, totalCost, discountsRemaining
                    ));
                }

                // Choice 2: Use discount
                if(discountsRemaining>0) {
                    int discountedCost = cost + toll / 2;
                    if (discountedCost < dist[nextCity][discountsRemaining - 1]) {
                        dist[nextCity][discountsRemaining - 1] = discountedCost;

                        pq.offer(new Node(
                            nextCity, discountedCost, discountsRemaining - 1
                        ));
                    }
                }

            }
        }

        return -1;
    }
}
