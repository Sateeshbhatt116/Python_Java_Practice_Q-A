class Solution {
    private static final long LIMIT = 2_000_000_001L; // just above the largest possible answer

    public int nthUglyNumber(int n, int a, int b, int c) {
        long ab = lcm(a, b);
        long ac = lcm(a, c);
        long bc = lcm(b, c);
        long abc = lcm(ab, c);

        long lo = 1, hi = 2_000_000_000L;
        while (lo < hi) {
            long mid = lo + (hi - lo) / 2;

            long count = mid / a + mid / b + mid / c
                       - mid / ab - mid / ac - mid / bc
                       + mid / abc;

            if (count >= n) hi = mid;
            else lo = mid + 1;
        }

        return (int) lo;
    }

    private long gcd(long x, long y) {
        while (y != 0) {
            long t = x % y;
            x = y;
            y = t;
        }
        return x;
    }

    // lcm capped at LIMIT so it never overflows
    private long lcm(long x, long y) {
        if (x >= LIMIT || y >= LIMIT) return LIMIT;
        long q = x / gcd(x, y);
        if (q > LIMIT / y) return LIMIT;
        return Math.min(q * y, LIMIT);
    }
}