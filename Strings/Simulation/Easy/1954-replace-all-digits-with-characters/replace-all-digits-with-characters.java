class Solution {
    /**
     * Approach : Using String Simulation Approach
     *
     * TC : O(n)
     * SC : O(n)
     */
    public String replaceDigits(String s) {
        int n = s.length();
        StringBuilder sb = new StringBuilder(); // SC : O(n)
        for (int i = 0; i < n; i++) {
            if ((i & 1) != 0) {
                // odd index - its a number
                int currentDigit = (s.charAt(i) - '0');
                int prevCharIndex = (s.charAt(i - 1) - 'a');
                char ch = (char) ('a' + (prevCharIndex + currentDigit));
                sb.append(ch);
            } else {
                sb.append(s.charAt(i));
            }
        }
        return sb.toString();
    }
}
