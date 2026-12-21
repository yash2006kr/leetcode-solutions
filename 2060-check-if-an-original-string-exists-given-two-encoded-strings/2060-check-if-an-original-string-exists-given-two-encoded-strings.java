class Solution {
    public boolean possiblyEquals(String s1, String s2) {
        Boolean[][][] memo = new Boolean[s1.length() + 1][s2.length() + 1][2001];
        return dfs(s1, s2, 0, 0, 0, memo);
    }

    private boolean dfs(String s1, String s2, int i, int j, int diff, Boolean[][][] memo) {
        int n = s1.length(), m = s2.length();
        if (i == n && j == m) {
            return diff == 0;
        }

        int offset = diff + 1000;
        if (memo[i][j][offset] != null) {
            return memo[i][j][offset];
        }

        boolean ans = false;

        // 1. If s1 is at a digit run, consume any prefix length as a wildcard balance
        if (i < n && Character.isDigit(s1.charAt(i))) {
            int num = 0;
            for (int k = i; k < n && k < i + 3 && Character.isDigit(s1.charAt(k)); k++) {
                num = num * 10 + (s1.charAt(k) - '0');
                if (dfs(s1, s2, k + 1, j, diff + num, memo)) {
                    ans = true;
                    break;
                }
            }
        }
        // 2. Else if s2 is at a digit run, consume any prefix length as a wildcard balance
        else if (j < m && Character.isDigit(s2.charAt(j))) {
            int num = 0;
            for (int k = j; k < m && k < j + 3 && Character.isDigit(s2.charAt(k)); k++) {
                num = num * 10 + (s2.charAt(k) - '0');
                if (dfs(s1, s2, i, k + 1, diff - num, memo)) {
                    ans = true;
                    break;
                }
            }
        }
        // 3. Both are at letters (or one finished while the other still has diff)
        else {
            if (diff == 0) {
                if (i < n && j < m && s1.charAt(i) == s2.charAt(j)) {
                    ans = dfs(s1, s2, i + 1, j + 1, 0, memo);
                }
            } else if (diff > 0) {
                // s1 has extra wildcard chars ahead; s2 must advance on a letter
                if (j < m) {
                    ans = dfs(s1, s2, i, j + 1, diff - 1, memo);
                }
            } else {
                // s2 has extra wildcard chars ahead; s1 must advance on a letter
                if (i < n) {
                    ans = dfs(s1, s2, i + 1, j, diff + 1, memo);
                }
            }
        }

        return memo[i][j][offset] = ans;
    }
}