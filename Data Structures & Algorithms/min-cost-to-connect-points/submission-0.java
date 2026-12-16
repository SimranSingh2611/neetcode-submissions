class Solution {
    public int minCostConnectPoints(int[][] points) {
        int n = points.length;
        Map<Integer, List<Node>> adj = buildGraph(points, n);
        return prims(adj, n);
    }

    private Map<Integer, List<Node>> buildGraph(int[][] points, int n) {
        Map<Integer, List<Node>> adj = new HashMap<>();

        for (int i = 0; i < n; i++)
            adj.put(i, new ArrayList<>());

        for (int u = 0; u < n; u++) {
            for (int v = u + 1; v < n; v++) {

                int wt = Math.abs(points[u][0] - points[v][0]) + Math.abs(points[u][1] - points[v][1]);

                adj.get(u).add(new Node(v, wt));
                adj.get(v).add(new Node(u, wt));
            }
        }

        return adj;
    }

    private int prims(Map<Integer, List<Node>> adj, int n) {

        boolean[] isInMst = new boolean[n];

        PriorityQueue<Node> minHeap = new PriorityQueue<>((a, b) -> (a.wt - b.wt));

        minHeap.add(new Node(0, 0));

        int minCost = 0;
        int count = 0;

        while (!minHeap.isEmpty() && count < n) {

            Node curr = minHeap.poll();

            int u = curr.v;
            int cost = curr.wt;

            if (isInMst[u])
                continue;

            isInMst[u] = true;
            count++;
            minCost += cost;

            for (Node neighbor : adj.get(u)) {
                int v = neighbor.v;
                int wt = neighbor.wt;

                if (!isInMst[v]) {
                    minHeap.add(new Node(v, wt));
                }
            }
        }

        return minCost;
    }

    private static final class Node {
        int v, wt;

        public Node(int v, int wt) {
            this.v = v;
            this.wt = wt;
        }
    }
}