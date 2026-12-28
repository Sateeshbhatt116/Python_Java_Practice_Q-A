class Solution {
    public int sortableIntegers(int[] nums) {
        int n = nums.length;

        int[] prefMax = new int[n];
        int[] suffMin = new int[n];
        int[] prefDrop = new int[n]; // prefDrop[i]: descents among pairs (0,1) .. (i-1,i)

        prefMax[0] = nums[0];
        for (int i = 1; i < n; i++) {
            prefMax[i] = Math.max(prefMax[i - 1], nums[i]);
            prefDrop[i] = prefDrop[i - 1] + (nums[i - 1] > nums[i] ? 1 : 0);
        }

        suffMin[n - 1] = nums[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            suffMin[i] = Math.min(suffMin[i + 1], nums[i]);
        }

        long ans = 0;
        for (int k = 1; k <= n; k++) {
            if (n % k == 0 && check(nums, prefMax, suffMin, prefDrop, k)) {
                ans += k;
            }
        }
        return (int) ans;
    }

    private boolean check(int[] nums, int[] prefMax, int[] suffMin, int[] prefDrop, int k) {
        int n = nums.length;

        for (int start = 0; start < n; start += k) {
            int end = start + k - 1;

            // cyclic descents of this block: internal ones plus the wrap-around pair
            int drops = prefDrop[end] - prefDrop[start];
            if (nums[end] > nums[start]) drops++;
            if (drops > 1) return false;

            // everything in this block must not exceed everything after it
            if (end + 1 < n && prefMax[end] > suffMin[end + 1]) return false;
        }

        return true;
    }
}