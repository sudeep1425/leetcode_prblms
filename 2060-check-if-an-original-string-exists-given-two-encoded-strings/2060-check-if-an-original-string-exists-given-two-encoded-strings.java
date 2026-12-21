class Solution {
    Boolean dp[][][];

    public boolean possiblyEquals(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();

        dp = new Boolean[n + 1][m + 1][2001];

        return solve(0, 0, 1000, s1, s2);
    }

    public boolean solve(int i, int j, int diff,
                         String s1, String s2) {

        if (i == s1.length() && j == s2.length()) {
            return diff == 1000;
        }

        if (dp[i][j][diff] != null) {
            return dp[i][j][diff];
        }

        boolean ans = false;

        // Process digits in s1
        if (i < s1.length() && Character.isDigit(s1.charAt(i))) {
            int num = 0;

            for (int k = i; k < Math.min(i + 3, s1.length())
                    && Character.isDigit(s1.charAt(k)); k++) {

                num = num * 10 + (s1.charAt(k) - '0');

                if (solve(k + 1, j, diff + num, s1, s2)) {
                    ans = true;
                    break;
                }
            }
        }

        // Process digits in s2
        if (!ans && j < s2.length()
                && Character.isDigit(s2.charAt(j))) {

            int num = 0;

            for (int k = j; k < Math.min(j + 3, s2.length())
                    && Character.isDigit(s2.charAt(k)); k++) {

                num = num * 10 + (s2.charAt(k) - '0');

                if (solve(i, k + 1, diff - num, s1, s2)) {
                    ans = true;
                    break;
                }
            }
        }

        // s1 has extra wildcard characters
        if (!ans && diff > 1000 && j < s2.length()
                && !Character.isDigit(s2.charAt(j))) {

            ans = solve(i, j + 1, diff - 1, s1, s2);
        }

        // s2 has extra wildcard characters
        else if (!ans && diff < 1000 && i < s1.length()
                && !Character.isDigit(s1.charAt(i))) {

            ans = solve(i + 1, j, diff + 1, s1, s2);
        }

        // Both characters are actual letters
        else if (!ans && diff == 1000
                && i < s1.length() && j < s2.length()
                && s1.charAt(i) == s2.charAt(j)
                && !Character.isDigit(s1.charAt(i))
                && !Character.isDigit(s2.charAt(j))) {

            ans = solve(i + 1, j + 1, diff, s1, s2);
        }

        return dp[i][j][diff] = ans;
    }
}