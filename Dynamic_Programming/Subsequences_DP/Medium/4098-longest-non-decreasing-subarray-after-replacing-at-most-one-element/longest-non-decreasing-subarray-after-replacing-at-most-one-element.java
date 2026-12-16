class Solution {
    /**
     * Approach: Prefix and Suffix Dynamic Programming
     *
     * TC: O(N)
     * SC: O(N)
     */
    public int longestSubarray(int[] nums) {
        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        left[0] = 1;
        right[n - 1] = 1;

        // Compute prefix non-decreasing lengths
        for (int i = 1; i < n; i++) {
            left[i] = nums[i] >= nums[i - 1]
                    ? left[i - 1] + 1 : 1;
        }

        // Compute suffix non-decreasing lengths
        for (int i = n - 2; i >= 0; i--) {
            right[i] = nums[i] <= nums[i + 1]
                     ? right[i + 1] + 1 : 1;
        }

        int maxLength = 1;

        for (int i = 0; i < n; i++) {

            // Case 1: No replacement
            maxLength = Math.max(maxLength, left[i]);

            // Case 2: Extend left subarray
            if (i > 0) {
                maxLength = Math.max(
                    maxLength, left[i - 1] + 1
                );
            }

            // Case 3: Extend right subarray
            if (i < n - 1) {
                maxLength = Math.max(
                    maxLength, right[i + 1] + 1
                );
            }

            // Case 4: Merge both subarrays
            if (i > 0 && i < n - 1
                    && nums[i - 1] <= nums[i + 1]) {

                maxLength = Math.max(
                    maxLength,
                    left[i - 1] + 1 + right[i + 1]
                );
            }
        }

        return maxLength;
    }
}
