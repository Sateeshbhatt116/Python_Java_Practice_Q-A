class Solution {
    public int minimumBuckets(String hamsters) {
        char[] c = hamsters.toCharArray();
        int n = c.length;
        int buckets = 0;

        for (int i = 0; i < n; i++) {
            if (c[i] != 'H') continue;

            if (i > 0 && c[i - 1] == 'B') {
                continue;                       // already fed from the left
            }

            if (i + 1 < n && c[i + 1] == '.') {
                c[i + 1] = 'B';                 // prefer the right side
                buckets++;
            } else if (i > 0 && c[i - 1] == '.') {
                c[i - 1] = 'B';                 // fall back to the left side
                buckets++;
            } else {
                return -1;
            }
        }

        return buckets;
    }
}