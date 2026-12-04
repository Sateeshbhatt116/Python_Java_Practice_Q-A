# First Matching Character From Both Ends

| Field | Value |
|-------|-------|
| **Platform** | LeetCode |
| **Difficulty** | Easy |
| **Language** | java |
| **Solved On** | December 4, 2026 |
| **Tags** | Two Pointers, String |
| **Link** | [View Problem](https://leetcode.com/problems/first-matching-character-from-both-ends/) |
| **Runtime** | 1 ms |
| **Memory** | 42.7 MB |

## Problem Description

<p>You are given a string <code>s</code> of length <code>n</code> consisting of lowercase English letters.</p>

<p>Return the smallest index <code>i</code> such that <code>s[i] == s[n - i - 1]</code>.</p>

<p>If no such index exists, return -1.</p>

<p>&nbsp;</p>
<p><span class="float-right -my-0.5 ml-2 inline-flex select-none items-center" data-example-lang-controls=""><span role="group" class="inline-flex h-6 items-center rounded-sd-md bg-sd-muted p-0.5" data-example-lang-toggle=""><button type="button" aria-pressed="true" class="h-5 max-w-[10rem] truncate whitespace-nowrap rounded-sd-sm border px-2 text-xs font-normal leading-none border-sd-border bg-sd-background text-sd-foreground">Original</button><button type="button" aria-pressed="false" class="h-5 max-w-[10rem] truncate whitespace-nowrap rounded-sd-sm border px-2 text-xs font-normal leading-none border-transparent text-sd-muted-foreground hover:text-sd-foreground">Java</button></span></span><strong class="example">Example 1:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">s = "abcacbd"</span></p>

<p><strong>Output:</strong> <span class="example-io">1</span></p>

<p><strong>Explanation:</strong></p>

<p>At index <code>i = 1</code>, <code>s[1]</code> and <code>s[5]</code> are both <code>'b'</code>.</p>

<p>No smaller index satisfies the condition, so the answer is 1.</p>
</div>

<p><strong class="example">Example 2:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">s = "abc"</span></p>

<p><strong>Output:</strong> <span class="example-io">1</span></p>

<p><strong>Explanation:</strong></p>

<p>​​​​​​​At index <code>i = 1</code>, the two compared positions coincide, so both characters are <code>'b'</code>.</p>

<p>No smaller index satisfies the condition, so the answer is 1.</p>
</div>

<p><strong class="example">Example 3:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">s = "abcdab"</span></p>

<p><strong>Output:</strong> <span class="example-io">-1</span></p>

<p><strong>Explanation:</strong></p>

<p>​​​​​​​For every index <code>i</code>, the characters at positions <code>i</code> and <code>n - i - 1</code> are different.</p>

<p>Therefore, no valid index exists, so the answer is -1.</p>
</div>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;= n == s.length &lt;= 100</code></li>
	<li><code>s</code> consists of lowercase English letters.</li>
</ul>


##  Top Community Optimal Approach

<details>
<summary>Click to expand</summary>

**Title**: Two Pointer Meet - Java
**Author**: [@zeldox](https://leetcode.com/zeldox/)
**Upvotes**: 0 👍
**Link**: [View Original Post](https://leetcode.com/problems/first-matching-character-from-both-ends/solutions/8025909/)

---

# Approach
Check each index i from the start: if s[i] == s[n-1-i], return i.

# Code
```java []
class Solution {
    public int firstMatchingIndex(String s) {
        int n=s.length();
        for(int i=0;i<n;i++) if(s.charAt(i)==s.charAt(n-1-i)) return i;
        return -1;
    }
}
```

</details>
