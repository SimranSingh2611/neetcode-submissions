class Solution {
    public List<List<Integer>> findCriticalAndPseudoCriticalEdges(int n, int[][] edges) {

        List<Integer> pseudoCritical = new ArrayList<>();
        List<Integer> critical = new ArrayList<>();

        List<Edge> sorted = new ArrayList<>();

        // Preserve the original indices
        Map<Edge, Integer> edgeToIndex = new HashMap<>();
        for (int i = 0; i < edges.length; i++) {
            Edge edge = new Edge(edges[i][0], edges[i][1], edges[i][2]);
            sorted.add(edge);
            edgeToIndex.put(edge, i);
        }

        // Sort according to weights
        sorted.sort((a, b) -> (a.getWeight() - b.getWeight()));

        // Calculate baseline MST cost
        int minCostMST = minimumCostOfMST(n, sorted, null, null);

        for (Edge currEdge : sorted) {
            int originalIndex = edgeToIndex.get(currEdge);
            int minCostBySkippingCurrEdge = minimumCostOfMSTByExcluding(n, sorted, currEdge);

            // Check if the edge is critical
            if (minCostBySkippingCurrEdge > minCostMST) {
                critical.add(originalIndex);
            } else {
                int minCostByIncludingCurrEdge = minimumCostOfMSTByIncluding(n, sorted, currEdge);
                // Check if the edge is pseudo-critical
                if (minCostByIncludingCurrEdge == minCostMST)
                    pseudoCritical.add(originalIndex);
            }
        }

        return Arrays.asList(critical, pseudoCritical);
    }


    private int minimumCostOfMSTByIncluding(int n, List<Edge> edges, Edge includedEdge) {
        return minimumCostOfMST(n, edges, null, includedEdge);
    }


    private int minimumCostOfMSTByExcluding(int n, List<Edge> edges, Edge excludedEdge) {
        return minimumCostOfMST(n, edges, excludedEdge, null);
    }

    private int minimumCostOfMST(int n, List<Edge> edges, Edge skip, Edge include) {
        int cost = 0;
        UnionFind uf = new UnionFind(n);

        // Force the edge into the MST
        if (include != null) {
            uf.union(include.getU(), include.getV());
            cost += include.getWeight();
        }

        for (Edge currEdge : edges) {
            // Skip the excluded edge
            if (currEdge == skip)
                continue;

            int u = currEdge.getU();
            int v = currEdge.getV();
            int wt = currEdge.getWeight();

            if (uf.union(u, v)) {
                cost += wt;
            }

            if (uf.numOfComponents() == 1)
                return cost;
        }
        return Integer.MAX_VALUE;
    }


    private static final class Edge {
        private final int u;
        private final int v;
        private final int weight;

        Edge(int u, int v, int weight) {
            this.u = u;
            this.v = v;
            this.weight = weight;
        }

        int getU() {
            return u;
        }

        int getV() {
            return v;
        }

        int getWeight() {
            return weight;
        }
    }


    private static class UnionFind {
        private int[] parent;
        private int[] rank;
        private int components;

        UnionFind(int n) {

            parent = new int[n];
            rank = new int[n];

            for (int i = 0; i < n; i++) {
                parent[i] = i;
                rank[i] = 1;
            }

            components = n;
        }

        public boolean union(int x, int y) {

            int parX = find(x);
            int parY = find(y);

            if (parX == parY) {
                return false;
            }

            if (rank[parX] > rank[parY]) {
                parent[parY] = parX;

            } else if (rank[parX] < rank[parY]) {
                parent[parX] = parY;

            } else {
                parent[parY] = parX;
                rank[parX] += 1;
            }

            components--;

            return true;
        }

        public int find(int x) {

            if (x == parent[x]) {
                return x;
            }

            return parent[x] = find(parent[x]);
        }

        public int numOfComponents() {
            return components;
        }

        public boolean isConnected(int x, int y) {
            return find(x) == find(y);
        }
    }
}