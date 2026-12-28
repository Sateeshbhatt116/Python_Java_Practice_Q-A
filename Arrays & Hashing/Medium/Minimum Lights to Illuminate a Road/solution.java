class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;

        // difference array of the ranges lit by existing bulbs
        int[] diff = new int[n + 1];
        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                int l = Math.max(0, i - v);
                int r = Math.min(n - 1, i + v);
                diff[l]++;
                diff[r + 1]--;
            }
        }

        boolean[] covered = new boolean[n];
        int run = 0;
        for (int i = 0; i < n; i++) {
            run += diff[i];
            covered[i] = run > 0;
        }

        // greedy: cover the leftmost uncovered position with a bulb at i + 1
        int count = 0;
        int i = 0;
        while (i < n) {
            if (covered[i]) {
                i++;
            } else {
                count++;
                i += 3; // positions i, i+1, i+2 are now lit
            }
        }

        return count;
    }
}