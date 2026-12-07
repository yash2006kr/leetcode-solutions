class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int buckets = 0;
        int lastBucket = -2;

        for (int i = 0; i < n; i++) {
            if (hamsters.charAt(i) == 'H') {
                // Already fed by a bucket placed at i - 1
                if (lastBucket == i - 1) {
                    continue;
                }
                // Greedily place on the right first so it can feed i + 2 too
                if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                    buckets++;
                    lastBucket = i + 1;
                } else if (i - 1 >= 0 && hamsters.charAt(i - 1) == '.') {
                    buckets++;
                    lastBucket = i - 1;
                } else {
                    return -1;
                }
            }
        }

        return buckets;
    }
}