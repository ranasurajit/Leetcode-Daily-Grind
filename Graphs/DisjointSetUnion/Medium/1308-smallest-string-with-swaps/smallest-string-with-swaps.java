class Solution {

    private int[] parent;
    private int[] rank;

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();

        parent = new int[n];
        rank = new int[n];

        // Initialize DSU
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        // Connect all swappable indices
        for (List<Integer> pair : pairs) {
            union(pair.get(0), pair.get(1));
        }

        // Store characters of each component in a Min Heap
        Map<Integer, PriorityQueue<Character>> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            int root = find(i);

            map.computeIfAbsent(root, k -> new PriorityQueue<>())
               .offer(s.charAt(i));
        }

        // Construct lexicographically smallest string
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < n; i++) {
            int root = find(i);
            result.append(map.get(root).poll());
        }

        return result.toString();
    }

    // Find with Path Compression
    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }

        return parent[x];
    }

    // Union by Rank
    private void union(int x, int y) {
        int rootX = find(x);
        int rootY = find(y);

        if (rootX == rootY) {
            return;
        }

        if (rank[rootX] < rank[rootY]) {
            parent[rootX] = rootY;
        } else if (rank[rootX] > rank[rootY]) {
            parent[rootY] = rootX;
        } else {
            parent[rootY] = rootX;
            rank[rootX]++;
        }
    }
}
