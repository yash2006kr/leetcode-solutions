import java.util.Arrays;

class Solution {
    private int n;
    private int[] score;
    private int[] prereqMask;
    private int[] memo;

    public int maxProfit(int n, int[][] edges, int[] score) {
        this.n = n;
        this.score = score;
        this.prereqMask = new int[n];

        for (int[] e : edges) {
            int u = e[0];
            int v = e[1];
            prereqMask[v] |= (1 << u);
        }

        int size = 1 << n;
        this.memo = new int[size];
        Arrays.fill(memo, -1);

        return dfs(0);
    }

    private int dfs(int mask) {
        int fullMask = (1 << n) - 1;
        if (mask == fullMask) {
            return 0;
        }
        if (memo[mask] != -1) {
            return memo[mask];
        }

        int pos = Integer.bitCount(mask) + 1;
        int best = 0;

        for (int u = 0; u < n; u++) {
            if ((mask & (1 << u)) == 0 && (mask & prereqMask[u]) == prereqMask[u]) {
                int gain = score[u] * pos + dfs(mask | (1 << u));
                if (gain > best) {
                    best = gain;
                }
            }
        }

        memo[mask] = best;
        return best;
    }
}