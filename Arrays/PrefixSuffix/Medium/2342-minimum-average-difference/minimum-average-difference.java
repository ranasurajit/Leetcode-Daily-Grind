class Solution {
    /**
     * Approach : Using Prefix Sum Approach
     *
     * TC : O(n) + O(n) + O(n) ~ O(n)
     * SC : O(n) + O(n) ~ O(n)
     */
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long[] prefix = new long[n]; // SC : O(n)
        prefix[0] = (long) nums[0];
        for (int i = 1; i < n; i++) { // TC : O(n)
            prefix[i] = nums[i] + prefix[i - 1];
        }
        long[] suffix = new long[n]; // SC : O(n)
        suffix[n - 1] = nums[n - 1];
        for (int i = n - 2; i >= 0; i--) { // TC : O(n)
            suffix[i] = nums[i] + suffix[i + 1];
        }
        long minAvgDiff = Long.MAX_VALUE;
        int minIndex = -1;
        for (int i = 0; i < n; i++) { // TC : O(n)
            long leftAvg = prefix[i] / (i + 1);
            long rightAvg = i == n - 1 ? 0 : suffix[i + 1] / (n - i - 1);
            long absDiff = Math.abs(leftAvg - rightAvg);
            if (minAvgDiff > absDiff) {
                minAvgDiff = absDiff;
                minIndex = i;
            }
        }
        return minIndex;
    }
}
