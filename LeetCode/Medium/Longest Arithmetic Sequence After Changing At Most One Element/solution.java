class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 2) return n;

        int[] f = new int[n];
        int[] g = new int[n];

        f[0] = 1;
        f[1] = 2;
        for (int i = 2; i < n; i++) {
            f[i] = (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) ? f[i - 1] + 1 : 2;
        }

        g[n - 1] = 1;
        g[n - 2] = 2;
        for (int i = n - 3; i >= 0; i--) {
            g[i] = (nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) ? g[i + 1] + 1 : 2;
        }

        int ans = 0;
        for (int len : f) {
            ans = Math.max(ans, len);
        }

        for (int i = 0; i < n; i++) {
            if (i > 0) {
                ans = Math.max(ans, f[i - 1] + 1);
            }
            if (i < n - 1) {
                ans = Math.max(ans, g[i + 1] + 1);
            }
            if (i > 0 && i < n - 1) {
                int diff = nums[i + 1] - nums[i - 1];
                if (diff % 2 == 0) {
                    int d = diff / 2;
                    int left = (i >= 2 && nums[i - 1] - nums[i - 2] == d) ? f[i - 1] : 1;
                    int right = (i + 2 < n && nums[i + 2] - nums[i + 1] == d) ? g[i + 1] : 1;
                    ans = Math.max(ans, left + 1 + right);
                }
            }
        }

        return ans;
    }
}