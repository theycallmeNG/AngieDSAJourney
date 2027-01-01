class Solution {
    public boolean isMatch(String s, String p) {

        int m = s.length();
        int n = p.length();

        // dp[i][j] indicates whether the first i characters of s
        // match the first j characters of p.
        boolean[][] dp = new boolean[m + 1][n + 1];

        // Empty string matches an empty pattern.
        dp[0][0] = true;

        // Handle patterns such as a*, a*b*, and a*b*c* matching empty text.
        for (int j = 2; j <= n; j++) {
            if (p.charAt(j - 1) == '*') {
                dp[0][j] = dp[0][j - 2];
            }
        }

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {

                char sChar = s.charAt(i - 1);
                char pChar = p.charAt(j - 1);

                // A matching character or '.' uses the previous diagonal state.
                if (pChar == '.' || pChar == sChar) {
                    dp[i][j] = dp[i - 1][j - 1];
                } else if (pChar == '*') {

                    char previous = p.charAt(j - 2);

                    // First possibility: '*' matches zero occurrences.
                    dp[i][j] = dp[i][j - 2];

                    // Second possibility: consume one more matching character.
                    if (previous == '.' || previous == sChar) {
                        dp[i][j] = dp[i][j] || dp[i - 1][j];
                    }
                }
            }
        }

        return dp[m][n];
    }
}