class Solution {
    /**
     * Approach: Contribution Technique + Last Occurrence
     *
     * TC : O(n)
     * SC : O(26) ~ O(1)
     */
    public long appealSum(String s) {
        int n = s.length();
        int[] lastSeen = new int[26];
        Arrays.fill(lastSeen, -1);
        long result = 0L;
        for (int i = 0; i < n; i++) { // TC : O(n)
            int index = s.charAt(i) - 'a';
            int left = i - lastSeen[index];
            int right = n - i;
            result += (long) left * right;
            lastSeen[index] = i;
        }
        return result;
    }
}
