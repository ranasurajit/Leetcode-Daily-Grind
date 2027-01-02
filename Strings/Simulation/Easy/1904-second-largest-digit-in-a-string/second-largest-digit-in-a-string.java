class Solution {
    /**
     * Approach : Using String Simulation Approach
     *
     * TC : O(n)
     * SC : O(1)
     */
    public int secondHighest(String s) {
        int n = s.length();
        int first = -1;
        int second = -1;
        for (int i = 0; i < n; i++) { // TC : O(n)
            char ch = s.charAt(i);
            if (Character.isDigit(ch)) {
                int digit = ch - '0';
                if (digit > first) {
                    second = first;
                    first = digit;
                } else if (digit > second && digit != first) {
                    second = digit;
                }
            }
        }
        return second;
    }
}
