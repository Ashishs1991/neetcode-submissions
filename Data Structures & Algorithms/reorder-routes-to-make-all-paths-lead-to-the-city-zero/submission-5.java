class Solution {
public int minReorder(int n, int[][] connections) {
    Map<Integer, List<Integer>> adj = new HashMap<>();
    Set<String> edges = new HashSet<>();
    boolean[] visit = new boolean[n];

    for (int[] con : connections) {
        int from = con[0];
        int to = con[1];
        edges.add(from + "," + to);
        adj.computeIfAbsent(from, k -> new ArrayList<>()).add(to);
        adj.computeIfAbsent(to, k -> new ArrayList<>()).add(from);
    }

    int changes = 0;
    Queue<Integer> queue = new LinkedList<>();
    queue.offer(0);
    visit[0] = true;

    while (!queue.isEmpty()) {
        int city = queue.poll();
        for (int nei : adj.getOrDefault(city, Collections.emptyList())) {
            if (visit[nei]) continue;
            if (!edges.contains(nei + "," + city)) changes++;
            visit[nei] = true;
            queue.offer(nei);
        }
    }

    return changes;
}
}
