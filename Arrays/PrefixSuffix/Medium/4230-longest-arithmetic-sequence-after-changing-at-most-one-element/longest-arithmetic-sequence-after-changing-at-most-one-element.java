class Solution {
    /**
     * Approach: Prefix and Suffix Dynamic Programming
     *
     * TC: O(N)
     * SC: O(N)
     */
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        left[0] = 1;
        left[1] = 2;

        right[n - 1] = 1;
        right[n - 2] = 2;

        // Step 1: Compute prefix arithmetic lengths
        for (int i = 2; i < n; i++) {
            if (nums[i] - nums[i - 1] ==
                nums[i - 1] - nums[i - 2]) {

                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 2;
            }
        }

        // Step 2: Compute suffix arithmetic lengths
        for (int i = n - 3; i >= 0; i--) {
            if (nums[i + 1] - nums[i] ==
                nums[i + 2] - nums[i + 1]) {

                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 2;
            }
        }

        int maxLength = 2;

        // Step 3: Try replacing each element
        for (int i = 0; i < n; i++) {

            // Case 1: No replacement
            maxLength = Math.max(maxLength, left[i]);

            // Case 2: Extend left arithmetic subarray
            if (i > 0) {
                maxLength = Math.max(
                    maxLength, left[i - 1] + 1
                );
            }

            // Case 3: Extend right arithmetic subarray
            if (i < n - 1) {
                maxLength = Math.max(
                    maxLength, right[i + 1] + 1
                );
            }

            // Case 4: Merge both sides
            if (i > 0 && i < n - 1) {

                int diff = nums[i + 1] - nums[i - 1];

                // Replacement must be an integer
                if (diff % 2 != 0) continue;

                int d = diff / 2;

                int leftLength = 1;
                int rightLength = 1;

                // Check whether left side has difference d
                if (i >= 2 &&
                    nums[i - 1] - nums[i - 2] == d) {

                    leftLength = left[i - 1];
                }

                // Check whether right side has difference d
                if (i + 2 < n &&
                    nums[i + 2] - nums[i + 1] == d) {

                    rightLength = right[i + 1];
                }

                maxLength = Math.max(
                    maxLength,
                    leftLength + 1 + rightLength
                );
            }
        }

        return maxLength;
    }
}
