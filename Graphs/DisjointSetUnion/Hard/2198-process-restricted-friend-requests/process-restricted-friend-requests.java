class Solution {
    private int[] parent;
    private int[] size;

    public boolean[] friendRequests(int n,
        int[][] restrictions, int[][] requests) {

        parent = new int[n];
        size = new int[n];

        // Initialize DSU
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        boolean[] result = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {

            int u = requests[i][0];
            int v = requests[i][1];

            int pu = find(u);
            int pv = find(v);

            // Already in the same component
            if (pu == pv) {
                result[i] = true;
                continue;
            }

            boolean allowed = true;

            // Check all restrictions before merging
            for (int[] restriction : restrictions) {

                int px = find(restriction[0]);
                int py = find(restriction[1]);

                if ((px == pu && py == pv) ||
                    (px == pv && py == pu)) {

                    allowed = false;
                    break;
                }
            }

            // Merge only if no restriction is violated
            if (allowed) {
                union(pu, pv);
                result[i] = true;
            }
        }

        return result;
    }

    // Find with Path Compression
    private int find(int node) {
        if (parent[node] != node) {
            parent[node] = find(parent[node]);
        }

        return parent[node];
    }

    // Union by Size
    private void union(int u, int v) {
        int pu = find(u);
        int pv = find(v);

        if (pu == pv) {
            return;
        }

        if (size[pu] < size[pv]) {
            parent[pu] = pv;
            size[pv] += size[pu];
        } else {
            parent[pv] = pu;
            size[pu] += size[pv];
        }
    }
}
