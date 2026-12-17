# Longest Arithmetic Sequence After Changing At Most One Element

| Field | Value |
|-------|-------|
| **Platform** | LeetCode |
| **Difficulty** | Medium |
| **Language** | java |
| **Solved On** | December 17, 2026 |
| **Tags** | Array, Enumeration |
| **Link** | [View Problem](https://leetcode.com/problems/longest-arithmetic-sequence-after-changing-at-most-one-element/) |
| **Runtime** | 26 ms |
| **Memory** | 165.6 MB |

## Problem Description

<p>You are given an integer array <code>nums</code>.</p>

<p>A <span data-keyword="subarray" class=" cursor-pointer relative text-dark-blue-s text-sm"><button type="button" aria-haspopup="dialog" aria-expanded="false" aria-controls="radix-_r_u_" data-state="closed" class="">subarray</button></span> is <strong>arithmetic</strong> if the difference between consecutive elements in the subarray is constant.</p>

<p>You can replace <strong>at most one</strong> element in <code>nums</code> with any <strong>integer</strong>. Then, you select an arithmetic subarray from <code>nums</code>.</p>

<p>Return an integer denoting the <strong>maximum</strong> length of the arithmetic subarray you can select.</p>

<p>&nbsp;</p>
<p><span class="float-right -my-0.5 ml-2 inline-flex select-none items-center" data-example-lang-controls=""><span role="group" class="inline-flex h-6 items-center rounded-sd-md bg-sd-muted p-0.5" data-example-lang-toggle=""><button type="button" aria-pressed="true" class="h-5 max-w-[10rem] truncate whitespace-nowrap rounded-sd-sm border px-2 text-xs font-normal leading-none border-sd-border bg-sd-background text-sd-foreground">Original</button><button type="button" aria-pressed="false" class="h-5 max-w-[10rem] truncate whitespace-nowrap rounded-sd-sm border px-2 text-xs font-normal leading-none border-transparent text-sd-muted-foreground hover:text-sd-foreground">Java</button></span></span><strong class="example">Example 1:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">nums = [9,7,5,10,1]</span></p>

<p><strong>Output:</strong> <span class="example-io">5</span></p>

<p><strong>Explanation:</strong></p>

<ul>
	<li>Replace <code>nums[3] = 10</code> with 3. The array becomes <code>[9, 7, 5, 3, 1]</code>.</li>
	<li>Select the subarray <code>[<u><strong>9, 7, 5, 3, 1</strong></u>]</code>, which is arithmetic because consecutive elements have a common difference of -2.</li>
</ul>
</div>

<p><strong class="example">Example 2:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">nums = [1,2,6,7]</span></p>

<p><strong>Output:</strong> <span class="example-io">3</span></p>

<p><strong>Explanation:</strong></p>

<ul>
	<li>Replace <code>nums[0] = 1</code> with -2. The array becomes <code>[-2, 2, 6, 7]</code>.</li>
	<li>Select the subarray <code>[<u><strong>-2, 2, 6</strong></u>, 7]</code>, which is arithmetic because consecutive elements have a common difference of 4.</li>
</ul>
</div>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>4 &lt;= nums.length &lt;= 10<sup>5</sup></code></li>
	<li><code>1 &lt;= nums[i] &lt;= 10<sup>5</sup></code></li>
</ul>

