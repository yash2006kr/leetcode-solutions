class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // 1. Mark coverage of existing working bulbs in O(n)
        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                int left = Math.max(0, i - v);
                int right = Math.min(n - 1, i + v);
                diff[left]++;
                diff[right + 1]--;
            }
        }

        // Prefix sum to mark visible positions
        boolean[] visible = new boolean[n];
        int cur = 0;
        for (int i = 0; i < n; i++) {
            cur += diff[i];
            if (cur > 0) {
                visible[i] = true;
            }
        }

        // 2. Greedy placement of additional bulbs (radius = 1)
        int added = 0;
        int i = 0;
        while (i < n) {
            if (visible[i]) {
                i++;
                continue;
            }
            int pos = Math.min(n - 1, i + 1);
            added++;
            i = pos + 2; // covers [pos - 1, pos + 1], so next uncovered is pos + 2
        }

        return added;
    }
}