class Solution {
    public int[][] validArrangement(int[][] pairs) {

        Map<Integer, Deque<Integer>> adj = new HashMap<>();
        Map<Integer, Integer> degree = new HashMap<>();

        // Build graph and calculate outdegree - indegree
        for (int[] pair : pairs) {
            int u = pair[0];
            int v = pair[1];

            adj.computeIfAbsent(u, k -> new ArrayDeque<>())
               .offer(v);

            degree.put(u, degree.getOrDefault(u, 0) + 1);
            degree.put(v, degree.getOrDefault(v, 0) - 1);
        }

        // Default starting vertex for an Eulerian Circuit
        int start = pairs[0][0];

        // Find starting vertex for an Eulerian Path
        for (int node : degree.keySet()) {
            if (degree.get(node) == 1) {
                start = node;
                break;
            }
        }

        // Hierholzer's Algorithm
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(start);

        int[][] result = new int[pairs.length][2];
        int index = pairs.length - 1;

        while (!stack.isEmpty()) {
            int node = stack.peek();

            if (adj.containsKey(node) && !adj.get(node).isEmpty()) {

                // Consume an outgoing edge
                stack.push(adj.get(node).poll());

            } else {

                // Backtrack when no outgoing edges remain
                int end = stack.pop();

                if (!stack.isEmpty()) {
                    result[index][0] = stack.peek();
                    result[index][1] = end;
                    index--;
                }
            }
        }

        return result;
    }
}
