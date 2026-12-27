# Apply Operations on Array to Maximize Sum of Squares

| Field | Value |
|-------|-------|
| **Platform** | LeetCode |
| **Difficulty** | Hard |
| **Language** | java |
| **Solved On** | December 27, 2026 |
| **Link** | [View Problem](https://leetcode.com/problems/apply-operations-on-array-to-maximize-sum-of-squares/) |
| **Runtime** | 65 ms |
| **Memory** | 79.8 MB |

## Problem Description

<p>You are given a <strong>0-indexed</strong> integer array <code>nums</code> and a <strong>positive</strong> integer <code>k</code>.</p>

<p>You can do the following operation on the array <strong>any</strong> number of times:</p>

<ul>
	<li>Choose any two distinct indices <code>i</code> and <code>j</code> and <strong>simultaneously</strong> update the values of <code>nums[i]</code> to <code>(nums[i] AND nums[j])</code> and <code>nums[j]</code> to <code>(nums[i] OR nums[j])</code>. Here, <code>OR</code> denotes the bitwise <code>OR</code> operation, and <code>AND</code> denotes the bitwise <code>AND</code> operation.</li>
</ul>

<p>You have to choose <code>k</code> elements from the final array and calculate the sum of their <strong>squares</strong>.</p>

<p>Return <em>the <strong>maximum</strong> sum of squares you can achieve</em>.</p>

<p>Since the answer can be very large, return it <strong>modulo</strong> <code>10<sup>9</sup> + 7</code>.</p>

<p>&nbsp;</p>
<p><span class="float-right -my-0.5 ml-2 inline-flex select-none items-center" data-example-lang-controls=""><span role="group" class="inline-flex h-6 items-center rounded-sd-md bg-sd-muted p-0.5" data-example-lang-toggle=""><button type="button" aria-pressed="true" class="h-5 max-w-[10rem] truncate whitespace-nowrap rounded-sd-sm border px-2 text-xs font-normal leading-none border-sd-border bg-sd-background text-sd-foreground">Original</button><button type="button" aria-pressed="false" class="h-5 max-w-[10rem] truncate whitespace-nowrap rounded-sd-sm border px-2 text-xs font-normal leading-none border-transparent text-sd-muted-foreground hover:text-sd-foreground">Java</button></span></span><strong class="example">Example 1:</strong></p>

<pre><strong>Input:</strong> nums = [2,6,5,8], k = 2
<strong>Output:</strong> 261
<strong>Explanation:</strong> We can do the following operations on the array:
- Choose i = 0 and j = 3, then change nums[0] to (2 AND 8) = 0 and nums[3] to (2 OR 8) = 10. The resulting array is nums = [0,6,5,10].
- Choose i = 2 and j = 3, then change nums[2] to (5 AND 10) = 0 and nums[3] to (5 OR 10) = 15. The resulting array is nums = [0,6,0,15].
We can choose the elements 15 and 6 from the final array. The sum of squares is 15<sup>2</sup> + 6<sup>2</sup> = 261.
It can be shown that this is the maximum value we can get.
</pre>

<p><strong class="example">Example 2:</strong></p>

<pre><strong>Input:</strong> nums = [4,5,4,7], k = 3
<strong>Output:</strong> 90
<strong>Explanation:</strong> We do not need to apply any operations.
We can choose the elements 7, 5, and 4 with a sum of squares: 7<sup>2</sup> + 5<sup>2</sup> + 4<sup>2</sup> = 90.
It can be shown that this is the maximum value we can get.
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;= k &lt;= nums.length &lt;= 10<sup>5</sup></code></li>
	<li><code>1 &lt;= nums[i] &lt;= 10<sup>9</sup></code></li>
</ul>


##  Top Community Optimal Approach

<details>
<summary>Click to expand</summary>

**Title**: [Java/C++/Python] Count Bits
**Author**: [@lee215](https://leetcode.com/lee215/)
**Upvotes**: 90 👍
**Link**: [View Original Post](https://leetcode.com/problems/apply-operations-on-array-to-maximize-sum-of-squares/solutions/4143971/)

---

# **Explanation**
Observe the effect of an operation on one bit:
`(1, 1) -> (1 & 1, 1 | 1) -> (1, 1)`
`(0, 0) -> (0 & 0, 0 | 0) -> (0, 0)`
`(0, 1) -> (0 & 1, 0 | 1) -> (0, 1)`
`(1, 0) -> (1 & 0, 1 | 0) -> (0, 1)`

The first three cases won\'t change anything,
the last case will move the bit from `A[i]` to `A[j]`.

So apply operation as many as possible,
it will sort the array on each bit,
from random array `[1,0,1,0,1,0,0]`,
to a sorted array `[0,0,0,0,1,1,1]`.


# **Explanation**
Count the number of `1` on each `32` bits,
and we will use these bits to construct the array again,
by use them in as late as possible in the array.
Then we can know the finally sorted array.

The core of this process is counting sort on each bit.
<br>

# **Complexity**
Time `O(32n)`
Space `O(32)`
<br>

**Java**
```java
    public int maxSum(List<Integer> A, int k) {
        int count[] = new int[32];
        long res = 0, cur = 0, mod = 1000000007;
        for (int a : A)
            for (int i = 0; i < 32; i++)
                if ((a & (1 << i)) != 0)
                    count[i]++;
        for (int j = 0; j < k; j++) {
            cur = 0;
            for (int i = 0; i < 32; i++) {
                if (count[i] > 0) {
                    count[i]--;
                    cur += 1 << i;
                }
            }
            res = (res + cur * cur % mod) % mod;
        }
        return (int)res;
    }
```

**C++**
```cpp
    int maxSum(vector<int>& A, int k) {
        vector<int> count(32);
        for (int a : A)
            for (int i = 0; i < 32; i++)
                if (a & (1 << i))
                    count[i]++;
        int res = 0, mod = 1e9 + 7;
        for (int j = 0; j < k; j++) {
            int cur = 0;
            for (int i = 0; i < 32; i++) {
                if (count[i] > 0) {
                    count[i]--;
                    cur += 1 << i;
                }
            }
            res = (res + 1L * cur * cur % mod) % mod;
        }
        return res;
    }
```

**Python**
```py
    def maxSum(self, A: List[int], k: int) -> int:
        count = [0] * 35
        for a in A:
            for i in range(35):
                if a & (1 << i):
                    count[i] += 1
        res = 0
        mod = 10 ** 9 + 7
        for j in range(k):
            cur = 0
            for i in range(35):
                if count[i]:
                    count[i] -= 1
                    cur += 1 << i
            res += cur * cur % mod
        return res % mod
```

**Shorter Python**
```py
    def maxSum(self, A: List[int], k: int) -> int:
        count = Counter(i for a in A for i in range(32) if a & (1 << i))
        return sum(sum((count[i] > j) << i for i in range(32)) ** 2 for j in range(k)) % (10 ** 9 + 7)
```



</details>
