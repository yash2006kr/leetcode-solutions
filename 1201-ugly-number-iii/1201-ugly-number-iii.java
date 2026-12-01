class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long la = a, lb = b, lc = c;
        long ab = lcm(la, lb);
        long bc = lcm(lb, lc);
        long ac = lcm(la, lc);
        long abc = lcm(ab, lc);

        long low = 1;
        long minDivisor = Math.min(la, Math.min(lb, lc));
        long high = Math.min(n * minDivisor, 2_000_000_000L);

        while (low < high) {
            long mid = low + (high - low) / 2;
            long uglyCount = countUgly(mid, la, lb, lc, ab, bc, ac, abc);

            if (uglyCount < n) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }

        return (int) low;
    }

    private long countUgly(long x, long a, long b, long c,
                           long ab, long bc, long ac, long abc) {
        return (x / a) + (x / b) + (x / c)
             - (x / ab) - (x / bc) - (x / ac)
             + (x / abc);
    }

    private long gcd(long x, long y) {
        while (y != 0) {
            long temp = x % y;
            x = y;
            y = temp;
        }
        return x;
    }

    private long lcm(long x, long y) {
        return (x / gcd(x, y)) * y;
    }
}