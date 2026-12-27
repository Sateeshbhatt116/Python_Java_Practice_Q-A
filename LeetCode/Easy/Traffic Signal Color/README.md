# Traffic Signal Color

| Field | Value |
|-------|-------|
| **Platform** | LeetCode |
| **Difficulty** | Easy |
| **Language** | java |
| **Solved On** | December 27, 2026 |
| **Link** | [View Problem](https://leetcode.com/problems/traffic-signal-color/) |
| **Runtime** | 2 ms |
| **Memory** | 42.9 MB |

## Problem Description

<p>You are given an integer <code>timer</code> representing the remaining time (in seconds) on a traffic signal.</p>

<p>The signal follows these rules:</p>

<ul>
	<li>If <code>timer == 0</code>, the signal is <code>"Green"</code></li>
	<li>If <code>timer == 30</code>, the signal is <code>"Orange"</code></li>
	<li>If <code>30 &lt; timer &lt;= 90</code>, the signal is <code>"Red"</code></li>
</ul>

<p>Return the current state of the signal. If none of the above conditions are met, return <code>"Invalid"</code>.</p>

<p>&nbsp;</p>
<p><span class="float-right -my-0.5 ml-2 inline-flex select-none items-center" data-example-lang-controls=""><span role="group" class="inline-flex h-6 items-center rounded-sd-md bg-sd-muted p-0.5" data-example-lang-toggle=""><button type="button" aria-pressed="true" class="h-5 max-w-[10rem] truncate whitespace-nowrap rounded-sd-sm border px-2 text-xs font-normal leading-none border-sd-border bg-sd-background text-sd-foreground">Original</button><button type="button" aria-pressed="false" class="h-5 max-w-[10rem] truncate whitespace-nowrap rounded-sd-sm border px-2 text-xs font-normal leading-none border-transparent text-sd-muted-foreground hover:text-sd-foreground">Java</button></span></span><strong class="example">Example 1:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">timer = 60</span></p>

<p><strong>Output:</strong> <span class="example-io">"Red"</span></p>

<p><strong>Explanation:</strong></p>

<p>Since <code>timer = 60</code>, and <code>30 &lt; timer &lt;= 90</code>, the answer is <code>"Red"</code>.</p>
</div>

<p><strong class="example">Example 2:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">timer = 5</span></p>

<p><strong>Output:</strong> <span class="example-io">"Invalid"</span></p>

<p><strong>Explanation:</strong></p>

<p>Since <code>timer = 5</code>, it does not satisfy any of the given conditions, the answer is <code>"Invalid"</code>.</p>
</div>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>0 &lt;= timer &lt;= 1000</code></li>
</ul>


##  Top Community Optimal Approach

<details>
<summary>Click to expand</summary>

**Title**: Simple Conditions - Java
**Author**: [@zeldox](https://leetcode.com/zeldox/)
**Upvotes**: 0 👍
**Link**: [View Original Post](https://leetcode.com/problems/traffic-signal-color/solutions/8025941/)

---

# Approach
Direct conditional checks as specified.

# Code
```java []
class Solution {
    public String trafficSignal(int timer) {
        if(timer==0) return "Green";
        if(timer==30) return "Orange";
        if(timer>30&&timer<=90) return "Red";
        return "Invalid";
    }
}
```

</details>
