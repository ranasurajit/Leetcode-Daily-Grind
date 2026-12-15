class Solution {
    /**
     * Approach: Greedy + Rectangle Boundary Detection
     *
     * TC: O(m x n)
     * SC: O(1) excluding output
     */
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;

        List<int[]> result = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                // Skip forested land
                if (land[i][j] == 0) continue;

                // Skip if farmland exists above
                if (i > 0 && land[i - 1][j] == 1) continue;

                // Skip if farmland exists on the left
                if (j > 0 && land[i][j - 1] == 1) continue;

                // Current cell is the top-left corner
                int r2 = i;
                int c2 = j;

                // Find bottom boundary
                while (r2 + 1 < m && land[r2 + 1][j] == 1) {
                    r2++;
                }

                // Find right boundary
                while (c2 + 1 < n && land[i][c2 + 1] == 1) {
                    c2++;
                }

                result.add(new int[]{i, j, r2, c2});
            }
        }

        return result.toArray(new int[result.size()][]);
    }
}
