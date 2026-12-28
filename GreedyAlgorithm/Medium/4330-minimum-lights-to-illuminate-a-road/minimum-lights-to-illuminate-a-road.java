class Solution {
    /**
     * Approach II : Using Greedy + Difference Array Approach
     *
     * TC : O(n)
     * SC : O(n)
     *
     * Accepted (999 / 999 testcases passed)
     */
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1]; // SC : O(n)
        for (int i = 0; i < n; i++) { // TC : O(n)
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);
                diff[left]++;
                diff[right + 1]--;
            }
        }
        int additionalBulbs = 0;
        int coverage = 0;
        for (int i = 0; i < n; i++) { // TC : O(n)
            coverage += diff[i];
            if (coverage == 0) {
                // place additional bulb here
                additionalBulbs++;
                int pos = Math.max(0, i + 1);
                int left = Math.max(0, pos - 1);
                int right = Math.min(n - 1, pos + 1);
                diff[left]++;
                diff[right + 1]--;
                coverage++;
            }
        }
        return additionalBulbs;
    }

    /**
     * Approach I : Using Greedy Approach
     *
     * TC : O(n²)
     * SC : O(n)
     *
     * Time Limit Exceeded (959 / 999 testcases passed)
     */
    public int minLightsGreedy(int[] lights) {
        int n = lights.length;
        boolean[] illuminated = new boolean[n]; // SC : O(n)
        for (int i = 0; i < n; i++) { // TC : O(n)
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);
                for (int j = left; j <= right; j++) { // TC : O(n)
                    illuminated[j] = true;
                }
            }
        }
        int additionalBulbs = 0;
        for (int i = n - 1; i >= 0; i--) { // TC : O(n)
            if (!illuminated[i]) {
                // place additional bulb here
                additionalBulbs++;
                int pos = Math.max(0, i - 1);
                int left = Math.max(0, pos - 1);
                int right = Math.min(n - 1, pos + 1);
                for (int j = left; j <= right; j++) { // TC : O(3)
                    illuminated[j] = true;
                }
            }
        }
        return additionalBulbs;
    }
}
