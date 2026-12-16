class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }

        int ans = 1;
        int prevLen = 0;
        int prevStart = -1;
        int l = 0;

        while (l < n) {
            int r = l;
            while (r + 1 < n && nums[r] <= nums[r + 1]) {
                r++;
            }

            int curLen = r - l + 1;
            ans = Math.max(ans, Math.min(n, curLen + 1));

            if (prevLen > 0) {
                boolean canReplaceCurStart = (curLen == 1) || (l + 1 < n && nums[l - 1] <= nums[l + 1]);
                boolean canReplacePrevEnd = (prevLen == 1) || (prevStart <= l - 2 && nums[l - 2] <= nums[l]);

                if (canReplaceCurStart || canReplacePrevEnd) {
                    ans = Math.max(ans, prevLen + curLen);
                }
            }

            prevLen = curLen;
            prevStart = l;
            l = r + 1;
        }

        return ans;
    }
}