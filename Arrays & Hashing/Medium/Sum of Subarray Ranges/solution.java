import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        int[] neg = new int[n];
        for (int i = 0; i < n; i++) {
            neg[i] = -nums[i];
        }

        // sumOfMax(neg) = -(sum of subarray minimums of nums)
        return sumOfMax(nums) + sumOfMax(neg);
    }

    private long sumOfMax(int[] a) {
        int n = a.length;
        int[] left = new int[n];   // previous index with value >= a[i], or -1
        int[] right = new int[n];  // next index with value > a[i], or n
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && a[stack.peek()] < a[i]) {
                stack.pop();
            }
            left[i] = stack.isEmpty() ? -1 : stack.peek();
            stack.push(i);
        }

        stack.clear();

        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() && a[stack.peek()] <= a[i]) {
                stack.pop();
            }
            right[i] = stack.isEmpty() ? n : stack.peek();
            stack.push(i);
        }

        long total = 0;
        for (int i = 0; i < n; i++) {
            total += (long) a[i] * (i - left[i]) * (right[i] - i);
        }
        return total;
    }
}