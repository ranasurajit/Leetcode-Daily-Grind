class Solution {
    /**
     * Approach : Using Hashing Approach
     *
     * TC : O(n)
     * SC : O(26) ~ O(1)
     */
    public int minDeletion(String s, int k) {
        int n = s.length();
        int[] freq = new int[26]; // SC : O(26)
        for (int i = 0; i < n; i++) { // TC : O(n)
            freq[s.charAt(i) - 'a']++;
        }
        Arrays.sort(freq); // TC : O(26 x log(26)) ~ O(26)
        int i = 25;
        for (i = 25; k > 0 && i >= 0; i--) { // TC : O(26)
            k--;
        }
        int deletions = 0;
        while (i >= 0) { // TC : O(26)
            if (freq[i] > 0) {
                deletions += freq[i];
            } else {
                break;
            }
            i--;
        }
        return deletions;
    }
}
