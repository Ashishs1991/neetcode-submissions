class Node {
    int city;
    int cost;

    Node(int city,int cost) {
        this.city = city;
        this.cost= cost;
    }
}
class Solution {
    public int minimumCost(int n, int[][] connections) {
        

        //create a graph
        Map<Integer,List<Node>> graph = new HashMap<>();

        for(int[] con : connections) {
            int from = con[0];
            int to = con[1];
            int cost = con[2];

            graph.computeIfAbsent(from, k -> new ArrayList<>()).add(new Node(to,cost));
            graph.computeIfAbsent(to, k -> new ArrayList<>()).add(new Node(from,cost));
        }

        boolean[] visited = new boolean[n+1];
        PriorityQueue<Node> pq = new PriorityQueue<>((a,b) -> Integer.compare(a.cost,b.cost));

        //initialize the priority Q
        pq.offer(new Node(1,0));
        int totalCost =0;
        int citiesConnected =0;

        while(!pq.isEmpty()) {
            Node node = pq.poll();
            int city = node.city;
            int cost = node.cost;
            

            //if the city is visted
            if(visited[city]) {
                continue;
            }
            
            visited[city] = true;
            
            totalCost+=cost;
            citiesConnected++;

            if (citiesConnected == n) {
                return totalCost;
            }

            for(Node nei : graph.getOrDefault(city,Collections.emptyList())) {
                int neiCity = nei.city;
                int neiCost= nei.cost;
                
                if(!visited[neiCity]) {
                    pq.offer(new Node(neiCity,neiCost));
                }
            }
        }

        return -1;
    }
}
