class Solution {
    private static final int[][] DIRECTIONS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public int minimumEffortPath(int[][] heights) {
        int cellCount = heights.length * heights[0].length;
        Map<Integer, List<Node>> adj = buildGraph(heights);
        int[] distFromSrc = dijkstra(0, adj, cellCount);
        return distFromSrc[cellCount - 1];
    }

    private Map<Integer, List<Node>> buildGraph(int[][] heights) {
        int rows = heights.length;
        int cols = heights[0].length;
        Map<Integer, List<Node>> adj = new HashMap<>();

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                int from = row * cols + col;
                for (int[] direction : DIRECTIONS) {
                    int nextRow = row + direction[0];
                    int nextCol = col + direction[1];
                    if (nextRow < 0 || nextRow >= rows || nextCol < 0 || nextCol >= cols) {
                        continue;
                    }

                    int to = nextRow * cols + nextCol;
                    int weight = Math.abs(heights[row][col] - heights[nextRow][nextCol]);
                    adj.computeIfAbsent(from, v -> new ArrayList<>()).add(new Node(to, weight));
                }
            }
        }
        return adj;
    }

    private int[] dijkstra(int src, Map<Integer, List<Node>> adj, int n) {
        int[] distFromSrc = new int[n];
        Arrays.fill(distFromSrc, Integer.MAX_VALUE);
        distFromSrc[src] = 0;

        PriorityQueue<Node> minHeap = new PriorityQueue<>(Comparator.comparingInt(Node::getWeight));
        minHeap.add(new Node(src, 0));

        while (!minHeap.isEmpty()) {
            Node currNode = minHeap.poll();
            int v = currNode.getV();

            if (currNode.getWeight() > distFromSrc[v]) {
                continue;
            }

            for (Node adjNode : adj.getOrDefault(v, Collections.emptyList())) {
                int nextV = adjNode.getV();
                int effortViaV = Math.max(distFromSrc[v], adjNode.getWeight());
                if (effortViaV < distFromSrc[nextV]) {
                    distFromSrc[nextV] = effortViaV;
                    minHeap.add(new Node(nextV, effortViaV));
                }
            }
        }

        return distFromSrc;
    }

    // Weight is the height difference in adj and the route's largest step in the heap.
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
