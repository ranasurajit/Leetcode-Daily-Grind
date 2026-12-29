class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {

        int totalMasks = 1 << n;

        int[] prerequisites = new int[n];

        // Build prerequisite bitmasks
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            prerequisites[v] |= (1 << u);
        }

        // DP initialization
        int[] dp = new int[totalMasks];

        java.util.Arrays.fill(dp, Integer.MIN_VALUE);
        dp[0] = 0;

        // Process every possible subset
        for (int mask = 0; mask < totalMasks; mask++) {

            if (dp[mask] == Integer.MIN_VALUE) {
                continue;
            }

            // Next 1-based position
            int position = Integer.bitCount(mask) + 1;

            // Try selecting every unprocessed node
            for (int node = 0; node < n; node++) {

                int bit = 1 << node;

                // Already processed
                if ((mask & bit) != 0) {
                    continue;
                }

                // Prerequisites not satisfied
                if ((prerequisites[node] & mask)
                        != prerequisites[node]) {
                    continue;
                }

                int nextMask = mask | bit;

                int newProfit = dp[mask]
                        + score[node] * position;

                dp[nextMask] = Math.max(
                        dp[nextMask],
                        newProfit
                );
            }
        }

        return dp[totalMasks - 1];
    }
}
