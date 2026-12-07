# Minimum Number of Food Buckets to Feed the Hamsters

| Field | Value |
|-------|-------|
| **Platform** | LeetCode |
| **Difficulty** | Medium |
| **Language** | java |
| **Solved On** | December 7, 2026 |
| **Tags** | String, Dynamic Programming, Greedy |
| **Link** | [View Problem](https://leetcode.com/problems/minimum-number-of-food-buckets-to-feed-the-hamsters/) |
| **Runtime** | 5 ms |
| **Memory** | 46.2 MB |

## Problem Description

<p>You are given a <strong>0-indexed</strong> string <code>hamsters</code> where <code>hamsters[i]</code> is either:</p>

<ul>
	<li><code>'H'</code> indicating that there is a hamster at index <code>i</code>, or</li>
	<li><code>'.'</code> indicating that index <code>i</code> is empty.</li>
</ul>

<p>You will add some number of food buckets at the empty indices in order to feed the hamsters. A hamster can be fed if there is at least one food bucket to its left or to its right. More formally, a hamster at index <code>i</code> can be fed if you place a food bucket at index <code>i - 1</code> <strong>and/or</strong> at index <code>i + 1</code>.</p>

<p>Return <em>the minimum number of food buckets you should <strong>place at empty indices</strong> to feed all the hamsters or </em><code>-1</code><em> if it is impossible to feed all of them</em>.</p>

<p>&nbsp;</p>
<p><span class="float-right -my-0.5 ml-2 inline-flex select-none items-center" data-example-lang-controls=""><span role="group" class="inline-flex h-6 items-center rounded-sd-md bg-sd-muted p-0.5" data-example-lang-toggle=""><button type="button" aria-pressed="true" class="h-5 max-w-[10rem] truncate whitespace-nowrap rounded-sd-sm border px-2 text-xs font-normal leading-none border-sd-border bg-sd-background text-sd-foreground">Original</button><button type="button" aria-pressed="false" class="h-5 max-w-[10rem] truncate whitespace-nowrap rounded-sd-sm border px-2 text-xs font-normal leading-none border-transparent text-sd-muted-foreground hover:text-sd-foreground">Java</button></span></span><strong class="example">Example 1:</strong></p>
<img alt="" src="https://assets.leetcode.com/uploads/2022/11/01/example1.png" style="width: 482px; height: 162px;">
<pre><strong>Input:</strong> hamsters = "H..H"
<strong>Output:</strong> 2
<strong>Explanation:</strong> We place two food buckets at indices 1 and 2.
It can be shown that if we place only one food bucket, one of the hamsters will not be fed.
</pre>

<p><strong class="example">Example 2:</strong></p>
<img alt="" src="https://assets.leetcode.com/uploads/2022/11/01/example2.png" style="width: 602px; height: 162px;">
<pre><strong>Input:</strong> hamsters = ".H.H."
<strong>Output:</strong> 1
<strong>Explanation:</strong> We place one food bucket at index 2.
</pre>

<p><strong class="example">Example 3:</strong></p>
<img alt="" src="https://assets.leetcode.com/uploads/2022/11/01/example3.png" style="width: 602px; height: 162px;">
<pre><strong>Input:</strong> hamsters = ".HHH."
<strong>Output:</strong> -1
<strong>Explanation:</strong> If we place a food bucket at every empty index as shown, the hamster at index 2 will not be able to eat.
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;= hamsters.length &lt;= 10<sup>5</sup></code></li>
	<li><code>hamsters[i]</code> is either<code>'H'</code> or <code>'.'</code>.</li>
</ul>


##  Top Community Optimal Approach

<details>
<summary>Click to expand</summary>

**Title**: [Java/Python] 1-Liner Solution
**Author**: [@lee215](https://leetcode.com/lee215/)
**Upvotes**: 189 👍
**Link**: [View Original Post](https://leetcode.com/problems/minimum-number-of-food-buckets-to-feed-the-hamsters/solutions/1598919/)

---

# **Explanation**
If `s == \'H\'`, return -1
If `s` starts with `HH\'`, return -1
If `s` ends with `HH\'`, return -1
If `s` has `\'HHH\'`, return -1

Each house `H` needs one bucket,
that\'s `s.count(\'H\')`
Each `\'H.H\'` can save one bucket by sharing one in the middle,
that\'s `s.count(\'H.H\')` (greedy count without overlap)
So return `s.count(\'H\') - s.count(\'H.H\')`
<br>

# **Key Point**
I\'m not greedy,
Python `count` is greedy for me,
Java `replace` is greedy for me.
<br>

# **Complexity**
Time `O(n)`
Space `O(1)`
<br>

**Python**
```py
    def minimumBuckets(self, s):
        return -1 if \'HHH\' in s or s[:2] == \'HH\' or s[-2:] == \'HH\' or s == \'H\' else s.count(\'H\') - s.count(\'H.H\')
```

**Java**
The number of "H" in `s` equals `n - s.replace("H", "").length()`
The number of "H.H" in `s` equals `n - s.replace("H.H", "  ").length()`
```java
    public int minimumBuckets(String s) {
        return (s.equals("H") || s.startsWith("HH") || s.endsWith("HH") || s.contains("HHH")) ?
               -1 : s.replace("H.H", "  ").length() - s.replace("H", "").length();
    }
```

**Python**
Regax soluiton from @stefan4trivia
```py
def minimumBuckets(self, s):
    return -1 if search(\'(^|H)H(H|$)\', s) else s.count(\'H\') - s.count(\'H.H\')
```

**Java**
Regax soluiton from @stefan4trivia
Java\'s matches is for full matches
```java
public int minimumBuckets(String s) {
    return s.matches("(.*H)?H(H.*)?") ? -1 : s.length() - s.replaceAll("H(.H)?",
}
```


</details>
