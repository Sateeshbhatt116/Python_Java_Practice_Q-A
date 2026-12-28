class Solution {
    private static final int MOD = 1_000_000_007;
    private int n;
    private long[] b1, b2;

    private void update(long[] b, int i, long v) {
        for (; i <= n + 1; i += i & -i) b[i] += v;
    }

    private long query(long[] b, int i) {
        long s = 0;
        for (; i > 0; i -= i & -i) s += b[i];
        return s;
    }

    // add v to positions l..r
    private void rangeAdd(int l, int r, long v) {
        update(b1, l, v);
        update(b1, r + 1, -v);
        update(b2, l, v * (l - 1));
        update(b2, r + 1, -v * r);
    }

    private long prefix(int i) {
        return query(b1, i) * i - query(b2, i);
    }

    private long rangeSum(int l, int r) {
        return prefix(r) - prefix(l - 1);
    }

    public int sumCounts(int[] nums) {
        n = nums.length;
        b1 = new long[n + 2];
        b2 = new long[n + 2];
        int[] last = new int[100_001]; // last 1-indexed position of each value, 0 if none

        long S = 0;   // sum of squared distinct counts over subarrays ending at r
        long ans = 0;

        for (int r = 1; r <= n; r++) {
            int v = nums[r - 1];
            int p = last[v];

            long T = rangeSum(p + 1, r);                      // current sum of f on [p+1, r]
            S = (S + 2 * (T % MOD) + (r - p)) % MOD;
            rangeAdd(p + 1, r, 1);

            last[v] = r;
            ans = (ans + S) % MOD;
        }

        return (int) ans;
    }
}