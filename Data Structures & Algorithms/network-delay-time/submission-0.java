class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        Map<Integer, List<Node>> adj = buildGraph(times);
        int[] distFromSrc = dijkstra(k - 1, adj, n); // contains shortest time from node k / src.
        int delay = 0;
        for (int distance : distFromSrc) {
            if (distance == Integer.MAX_VALUE) {
                return -1;
            }
            delay = Math.max(delay, distance);
        }
        return delay;
    }

    private Map<Integer, List<Node>> buildGraph(int[][] times) {
        Map<Integer, List<Node>> adj = new HashMap<>();
        // Convert the problem's 1-based labels to 0-based indices.
        for (int[] edge : times) {
            int from = edge[0] - 1;
            int to = edge[1] - 1;
            int cost = edge[2];
            adj.computeIfAbsent(from, v -> new ArrayList<>()).add(new Node(to, cost));
        }
        return adj;
    }

    private int[] dijkstra(int src, Map<Integer, List<Node>> adj, int n) {
        int[] distFromSrc = new int[n];
        Arrays.fill(distFromSrc, Integer.MAX_VALUE);
        distFromSrc[src] = 0;
        
        // minHeap based on weight
        PriorityQueue<Node> minHeap = new PriorityQueue<>((a, b) -> a.getWeight() - b.getWeight()); 
        minHeap.add(new Node(src, 0));

        while (!minHeap.isEmpty()) {
            Node currNode = minHeap.poll();
            int v = currNode.getV();

            // A better route may have been queued since this entry was added.
            if (currNode.getWeight() > distFromSrc[v]) {
                continue;
            }

            for (Node adjNode : adj.getOrDefault(v, Collections.emptyList())) {
                int nextV = adjNode.getV();
                int distToAdjNodeViaV = distFromSrc[v] + adjNode.getWeight();

                if (distToAdjNodeViaV < distFromSrc[nextV]) {
                    distFromSrc[nextV] = distToAdjNodeViaV;
                    minHeap.add(new Node(nextV, distToAdjNodeViaV));
                }
            }
        }

        return distFromSrc;
    }

    // Weight is the edge weight in adj and the cumulative distance in the heap.
    private static final class Node {
        private final int v;
        private final int weight;

        Node(int v, int weight) {
            this.v = v;
            this.weight = weight;
        }

        int getV() {
            return v;
        }

        int getWeight() {
            return weight;
        }
    }
}
