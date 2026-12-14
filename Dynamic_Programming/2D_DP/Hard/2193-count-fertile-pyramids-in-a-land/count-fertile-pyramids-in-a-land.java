class Solution {
    /**
     * Approach: Single Array Space Optimized DP
     *
     * TC: O(M * N)
     * SC: O(N)
     */
    public int countPyramids(int[][] grid) {
        int m = grid.length;

        return count(grid, m - 1, -1, -1)
             + count(grid, 0, m, 1);
    }

    private int count(int[][] grid, int start, int end, int step) {
        int n = grid[0].length;
        int[] dp = new int[n];

        int count = 0;

        for (int i = start; i != end; i += step) {
            int left = 0;

            for (int j = 0; j < n; j++) {
                // Preserve previous row's current value
                int center = dp[j];

                dp[j] = grid[i][j];

                if (grid[i][j] == 1 && j > 0 && j < n - 1) {
                    dp[j] = 1 + Math.min(
                        center,
                        Math.min(left, dp[j + 1])
                    );

                    count += dp[j] - 1;
                }

                // Preserve previous row's left value
                left = center;
            }
        }

        return count;
    }
}
