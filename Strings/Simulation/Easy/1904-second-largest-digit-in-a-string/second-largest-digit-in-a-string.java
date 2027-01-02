class Solution {
    /**
     * Approach : Using String Simulation Approach
     *
     * TC : O(n)
     * SC : O(1)
     */
    public int secondHighest(String s) {
        int first = -1;
        int second = -1;
        for (char ch : s.toCharArray()) { // TC : O(n)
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
