class Solution {
    /**
     * Approach : Using Stack + StringBuilder Approach
     *
     * TC : O(n) + O(n) ~ O(n)
     * SC : O(n) + O(n) ~ O(n)
     */
    public String resultingString(String s) {
        int n = s.length();
        Stack<Integer> st = new Stack<>(); // SC : O(n)
        for (int i = 0; i < n; i++) { // TC : O(n)
            int charIdx = s.charAt(i) - 'a';
            if (st.isEmpty()) {
                st.push(charIdx);
            } else {
                int lastIdx = st.peek();
                if (charIdx == ((lastIdx + 1) % 26) || 
                    charIdx == ((lastIdx - 1 + 26) % 26)) {
                    // then don't add the character index but remove last
                    st.pop();
                } else {
                    st.push(charIdx);
                }
            }
        }
        StringBuilder sb = new StringBuilder(); // SC : O(n)
        while (!st.isEmpty()) { // TC : O(n)
            sb.append((char) (st.pop() + 'a'));
        }
        return sb.reverse().toString();
    }
}
