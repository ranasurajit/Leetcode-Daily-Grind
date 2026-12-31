class Solution {
    /**
     * Approach : Using Graph + Indegrees Approach
     *
     * TC : O(n) + O(n) ~ O(n)
     * SC : O(n)
     */
    public int findCenter(int[][] edges) {
        int n = edges.length;
        int[] indegrees = new int[n + 1]; // SC : O(n)
        for (int[] edge : edges) { // TC : O(n)
            int u = edge[0] - 1; // converting in 0-based index
            int v = edge[1] - 1; // converting in 0-based index
            indegrees[u]++;
            indegrees[v]++;
        }
        for (int u = 0; u <= n; u++) { // TC : O(n)
            // the center of star graph will have indgree = n - 1
            if (indegrees[u] == n) {
                return u + 1; // returning answer in 1 based index
            }
        }
        return -1;
    }
}
