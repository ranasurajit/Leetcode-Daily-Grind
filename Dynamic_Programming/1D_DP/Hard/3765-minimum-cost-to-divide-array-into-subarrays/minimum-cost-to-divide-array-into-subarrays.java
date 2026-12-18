class Solution {
    /**
     * Approach: Dynamic Programming + Prefix Sum
     *
     * TC: O(N * N)
     * SC: O(N)
     */
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;

        long[] prefixNums = new long[n + 1];
        long[] prefixCost = new long[n + 1];

        // Step 1: Calculate prefix sums
        for (int i = 0; i < n; i++) {
            prefixNums[i + 1] = prefixNums[i] + nums[i];
            prefixCost[i + 1] = prefixCost[i] + cost[i];
        }

        long[] dp = new long[n + 1];
        Arrays.fill(dp, Long.MAX_VALUE);

        // Base case
        dp[0] = 0;

        // Step 2: Partition DP
        for (int i = 1; i <= n; i++) {

            // Try every possible starting index
            // of the last subarray
            for (int j = 0; j < i; j++) {

                long subarrayCost =
                    prefixNums[i] *
                    (prefixCost[i] - prefixCost[j]);

                long partitionCost =
                    (long) k *
                    (prefixCost[n] - prefixCost[j]);

                long totalCost =
                    dp[j] + subarrayCost + partitionCost;

                dp[i] = Math.min(dp[i], totalCost);
            }
        }

        return dp[n];
    }
}
