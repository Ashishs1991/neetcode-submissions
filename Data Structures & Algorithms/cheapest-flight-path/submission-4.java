class Node {
    int city;
    int cost;
    int stops;

    public Node(int city, int cost) {
        this.city = city;
        this.cost = cost;
    }

    public Node(int city, int cost, int stops) {
        this.city = city;
        this.cost = cost;
        this.stops = stops;
    }
}

class Solution {
    public int findCheapestPrice(int n, int[][] flights,
                                 int src, int dst, int k) {

        HashMap<Integer, List<Node>> graph = new HashMap<>();

        // 1. Build the directed graph
        for (int[] flight : flights) {

            int from = flight[0];
            int to = flight[1];
            int cost = flight[2];

            graph.computeIfAbsent(from, key -> new ArrayList<>())
                 .add(new Node(to, cost));
        }

        // 2. Optimize cost, not stops
        PriorityQueue<Node> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a.cost, b.cost)
        );

        // 3. Track minimum cost for each city and flights used
        int[][] dist = new int[n][k + 2];

        for (int[] row : dist) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }

        // 4. Initialize starting state
        dist[src][0] = 0;
        pq.offer(new Node(src, 0, 0));

        // 5. State-Space Dijkstra
        while (!pq.isEmpty()) {

            Node node = pq.poll();

            int city = node.city;
            int cost = node.cost;
            int stops = node.stops;

            // Skip outdated states
            if (cost > dist[city][stops]) {
                continue;
            }

            // Destination reached
            if (city == dst) {
                return cost;
            }

            // Maximum allowed flights reached
            if (stops == k + 1) {
                continue;
            }

            // Explore neighbours
            for (Node nei : graph.getOrDefault(
                    city, Collections.emptyList())) {

                int neiCity = nei.city;
                int neiCost = nei.cost;

                int newCost = cost + neiCost;
                int newStops = stops + 1;

                // Relax the edge for this particular state
                if (newCost < dist[neiCity][newStops]) {

                    dist[neiCity][newStops] = newCost;

                    pq.offer(new Node(
                        neiCity, newCost, newStops
                    ));
                }
            }
        }

        return -1;
    }
}