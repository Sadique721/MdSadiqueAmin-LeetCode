
import java.util.*;

class Solution {

    private Boolean[][][] memo;

    public boolean possiblyEquals(String s1, String s2) {

        int n = s1.length();
        int m = s2.length();

        // diff range: -1000 to +1000
        memo = new Boolean[n + 1][m + 1][2001];

        return dfs(s1, s2, 0, 0, 0);
    }

    private boolean dfs(
        String s1,
        String s2,
        int i,
        int j,
        int diff
    ) {

        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        int offset = diff + 1000;

        if (memo[i][j][offset] != null) {
            return memo[i][j][offset];
        }

        boolean result = false;

        // Case 1: Parse digits from s1
        int num = 0;

        for (int p = i;
             p < s1.length() && Character.isDigit(s1.charAt(p));
             p++) {

            num = num * 10 + (s1.charAt(p) - '0');

            if (dfs(s1, s2, p + 1, j, diff + num)) {
                result = true;
                break;
            }
        }

        // Case 2: Parse digits from s2
        num = 0;

        if (!result) {
            for (int p = j;
                 p < s2.length() && Character.isDigit(s2.charAt(p));
                 p++) {

                num = num * 10 + (s2.charAt(p) - '0');

                if (dfs(s1, s2, i, p + 1, diff - num)) {
                    result = true;
                    break;
                }
            }
        }

        // Case 3: s1 has extra wildcard characters
        if (!result && diff > 0 && j < s2.length()
                && Character.isLetter(s2.charAt(j))) {

            result = dfs(s1, s2, i, j + 1, diff - 1);
        }

        // Case 4: s2 has extra wildcard characters
        if (!result && diff < 0 && i < s1.length()
                && Character.isLetter(s1.charAt(i))) {

            result = dfs(s1, s2, i + 1, j, diff + 1);
        }

        // Case 5: Both have matching letters
        if (!result && diff == 0
                && i < s1.length()
                && j < s2.length()
                && Character.isLetter(s1.charAt(i))
                && Character.isLetter(s2.charAt(j))
                && s1.charAt(i) == s2.charAt(j)) {

            result = dfs(s1, s2, i + 1, j + 1, 0);
        }

        memo[i][j][offset] = result;

        return result;
    }
}
