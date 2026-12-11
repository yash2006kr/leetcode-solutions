class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        if (n > m) {
            return false;
        }

        // 1. Check if s is already a subsequence of t (at most one replacement => 0 is allowed)
        if (isSubsequence(s, t)) {
            return true;
        }

        // leftEnd[i] = smallest index in t where s[0..i-1] finishes matching (-1 if empty)
        int[] leftEnd = new int[n];
        int j = 0;
        for (int i = 0; i < n; i++) {
            if (i == 0) {
                leftEnd[i] = -1;
            } else {
                while (j < m && t.charAt(j) != s.charAt(i - 1)) {
                    j++;
                }
                if (j == m) {
                    leftEnd[i] = m; // impossible
                } else {
                    leftEnd[i] = j;
                    j++;
                }
            }
        }

        // rightStart[i] = largest index in t where s[i+1..n-1] starts matching (m if empty)
        int[] rightStart = new int[n];
        int k = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            if (i == n - 1) {
                rightStart[i] = m;
            } else {
                while (k >= 0 && t.charAt(k) != s.charAt(i + 1)) {
                    k--;
                }
                if (k < 0) {
                    rightStart[i] = -1; // impossible
                } else {
                    rightStart[i] = k;
                    k--;
                }
            }
        }

        // 2. Try replacing s[i] with any lowercase letter; need >= 1 char in t strictly between
        for (int i = 0; i < n; i++) {
            if (leftEnd[i] != m && rightStart[i] != -1) {
                if (rightStart[i] - leftEnd[i] >= 2) {
                    return true;
                }
            }
        }

        return false;
    }

    private boolean isSubsequence(String s, String t) {
        int i = 0, j = 0;
        while (i < s.length() && j < t.length()) {
            if (s.charAt(i) == t.charAt(j)) {
                i++;
            }
            j++;
        }
        return i == s.length();
    }
}