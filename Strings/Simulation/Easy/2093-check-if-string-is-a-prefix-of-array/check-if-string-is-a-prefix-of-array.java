class Solution {
    /**
     * Approach : Using String Simulation Approach
     *
     * TC : O(n)
     * SC : O(n) 
     */
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder(); // SC : O(n)
        for (String word : words) { // TC : O(n)
            sb.append(word);
            if (sb.toString().equals(s)) {
                return true;
            }
        }
        return false;
    }
}
