class Solution {
    /**
     * Approach: Recursion + 3D DP (Memoization)
     *
     * TC: O(M x N x D)
     * SC: O(M x N x D)
     *
     * D = 1999 possible difference values
     */

    private static final int OFFSET = 999;

    public boolean possiblyEquals(String s1, String s2) {
        int m = s1.length();
        int n = s2.length();

        // 0  -> Not computed
        // 1  -> True
        // -1 -> False
        byte[][][] dp = new byte[m + 1][n + 1][1999];

        return solve(s1, s2, 0, 0, 0, dp);
    }

    private boolean solve(String s1, String s2,
                          int i, int j, int diff,
                          byte[][][] dp) {

        int m = s1.length();
        int n = s2.length();

        // Base case
        if (i == m && j == n) {
            return diff == 0;
        }

        int index = diff + OFFSET;

        // Return memoized result
        if (dp[i][j][index] != 0) {
            return dp[i][j][index] == 1;
        }

        // Case 1: Parse digits from s1
        if (diff <= 0) {
            int num = 0;

            for (int p = i; p < m &&
                 Character.isDigit(s1.charAt(p)); p++) {

                num = num * 10 + (s1.charAt(p) - '0');

                if (solve(s1, s2, p + 1, j,
                          diff + num, dp)) {

                    dp[i][j][index] = 1;
                    return true;
                }
            }
        }

        // Case 2: Parse digits from s2
        if (diff >= 0) {
            int num = 0;

            for (int p = j; p < n &&
                 Character.isDigit(s2.charAt(p)); p++) {

                num = num * 10 + (s2.charAt(p) - '0');

                if (solve(s1, s2, i, p + 1,
                          diff - num, dp)) {

                    dp[i][j][index] = 1;
                    return true;
                }
            }
        }

        // Case 3: s1 has unmatched characters
        // Consume a literal character from s2
        if (diff > 0 && j < n &&
            Character.isLetter(s2.charAt(j))) {

            if (solve(s1, s2, i, j + 1,
                      diff - 1, dp)) {

                dp[i][j][index] = 1;
                return true;
            }
        }

        // Case 4: s2 has unmatched characters
        // Consume a literal character from s1
        if (diff < 0 && i < m &&
            Character.isLetter(s1.charAt(i))) {

            if (solve(s1, s2, i + 1, j,
                      diff + 1, dp)) {

                dp[i][j][index] = 1;
                return true;
            }
        }

        // Case 5: Both strings are aligned
        // Literal characters must match
        if (diff == 0 && i < m && j < n &&
            Character.isLetter(s1.charAt(i)) &&
            s1.charAt(i) == s2.charAt(j)) {

            if (solve(s1, s2, i + 1, j + 1,
                      0, dp)) {

                dp[i][j][index] = 1;
                return true;
            }
        }

        // No valid encoding combination exists
        dp[i][j][index] = -1;

        return false;
    }
}
