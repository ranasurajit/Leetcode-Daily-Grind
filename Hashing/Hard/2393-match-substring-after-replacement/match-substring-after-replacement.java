class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = s.length();
        int m = sub.length();

        boolean[][] allowed = new boolean[128][128];

        // Store all allowed replacements
        for (char[] mapping : mappings) {
            allowed[mapping[0]][mapping[1]] = true;
        }

        // Every character can match itself
        for (int i = 0; i < 128; i++) {
            allowed[i][i] = true;
        }

        // Check every possible substring of length m
        for (int i = 0; i <= n - m; i++) {
            int j = 0;

            while (j < m &&
                   allowed[sub.charAt(j)][s.charAt(i + j)]) {
                j++;
            }

            // All characters matched
            if (j == m) {
                return true;
            }
        }

        return false;
    }
}
