class Solution {
    public int divide(int dividend, int divisor) {
        if (divisor == 1) return dividend;
        if (divisor == -1) {
            return dividend == Integer.MIN_VALUE ? Integer.MAX_VALUE : -dividend;
        }

        boolean negative = (dividend < 0) != (divisor < 0);

        // work with negative values so that MIN_VALUE never overflows
        int a = dividend > 0 ? -dividend : dividend;
        int b = divisor > 0 ? -divisor : divisor;

        final int HALF_MIN = Integer.MIN_VALUE >> 1; // -2^30
        int result = 0;

        while (a <= b) {
            int value = b;
            int multiple = 1;

            // double while the doubled value cannot overflow and still fits into a
            while (value >= HALF_MIN && a <= (value << 1)) {
                value <<= 1;
                multiple <<= 1;
            }

            a -= value;
            result += multiple;
        }

        return negative ? -result : result;
    }
}