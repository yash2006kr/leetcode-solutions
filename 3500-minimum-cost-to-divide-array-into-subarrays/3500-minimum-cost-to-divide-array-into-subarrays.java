class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;

        long[] prefNums = new long[n + 1];
        long[] prefCost = new long[n + 1];
        for (int i = 0; i < n; i++) {
            prefNums[i + 1] = prefNums[i] + nums[i];
            prefCost[i + 1] = prefCost[i] + cost[i];
        }

        long[] sufCost = new long[n + 1];
        for (int i = n - 1; i >= 0; i--) {
            sufCost[i] = sufCost[i + 1] + cost[i];
        }

        long[] dp = new long[n + 1];
        for (int i = n - 1; i >= 0; i--) {
            long best = Long.MAX_VALUE;
            for (int j = i; j < n; j++) {
                long subNums = prefNums[j + 1] + k;
                long subCost = prefCost[j + 1] - prefCost[i];
                long current = subNums * subCost;

                long suffixShift = (long) k * sufCost[j + 1];
                long total = current + dp[j + 1] + suffixShift;

                if (total < best) {
                    best = total;
                }
            }
            dp[i] = best;
        }

        return dp[0];
    }
}