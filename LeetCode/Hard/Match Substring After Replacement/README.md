# Match Substring After Replacement

| Field | Value |
|-------|-------|
| **Platform** | LeetCode |
| **Difficulty** | Hard |
| **Language** | java |
| **Solved On** | December 9, 2026 |
| **Tags** | Array, Hash Table, String, String Matching |
| **Link** | [View Problem](https://leetcode.com/problems/match-substring-after-replacement/) |
| **Runtime** | 107 ms |
| **Memory** | 46.5 MB |

## Problem Description

<p>You are given two strings <code>s</code> and <code>sub</code>. You are also given a 2D character array <code>mappings</code> where <code>mappings[i] = [old<sub>i</sub>, new<sub>i</sub>]</code> indicates that you may perform the following operation <strong>any</strong> number of times:</p>

<ul>
	<li><strong>Replace</strong> a character <code>old<sub>i</sub></code> of <code>sub</code> with <code>new<sub>i</sub></code>.</li>
</ul>

<p>Each character in <code>sub</code> <strong>cannot</strong> be replaced more than once.</p>

<p>Return <code>true</code><em> if it is possible to make </em><code>sub</code><em> a substring of </em><code>s</code><em> by replacing zero or more characters according to </em><code>mappings</code>. Otherwise, return <code>false</code>.</p>

<p>A <strong>substring</strong> is a contiguous non-empty sequence of characters within a string.</p>

<p>&nbsp;</p>
<p><span class="float-right -my-0.5 ml-2 inline-flex select-none items-center" data-example-lang-controls=""><span role="group" class="inline-flex h-6 items-center rounded-sd-md bg-sd-muted p-0.5" data-example-lang-toggle=""><button type="button" aria-pressed="true" class="h-5 max-w-[10rem] truncate whitespace-nowrap rounded-sd-sm border px-2 text-xs font-normal leading-none border-sd-border bg-sd-background text-sd-foreground">Original</button><button type="button" aria-pressed="false" class="h-5 max-w-[10rem] truncate whitespace-nowrap rounded-sd-sm border px-2 text-xs font-normal leading-none border-transparent text-sd-muted-foreground hover:text-sd-foreground">Java</button></span></span><strong class="example">Example 1:</strong></p>

<pre><strong>Input:</strong> s = "fool3e7bar", sub = "leet", mappings = [["e","3"],["t","7"],["t","8"]]
<strong>Output:</strong> true
<strong>Explanation:</strong> Replace the first 'e' in sub with '3' and 't' in sub with '7'.
Now sub = "l3e7" is a substring of s, so we return true.</pre>

<p><strong class="example">Example 2:</strong></p>

<pre><strong>Input:</strong> s = "fooleetbar", sub = "f00l", mappings = [["o","0"]]
<strong>Output:</strong> false
<strong>Explanation:</strong> The string "f00l" is not a substring of s and no replacements can be made.
Note that we cannot replace '0' with 'o'.
</pre>

<p><strong class="example">Example 3:</strong></p>

<pre><strong>Input:</strong> s = "Fool33tbaR", sub = "leetd", mappings = [["e","3"],["t","7"],["t","8"],["d","b"],["p","b"]]
<strong>Output:</strong> true
<strong>Explanation:</strong> Replace the first and second 'e' in sub with '3' and 'd' in sub with 'b'.
Now sub = "l33tb" is a substring of s, so we return true.

</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;= sub.length &lt;= s.length &lt;= 5000</code></li>
	<li><code>0 &lt;= mappings.length &lt;= 1000</code></li>
	<li><code>mappings[i].length == 2</code></li>
	<li><code>old<sub>i</sub> != new<sub>i</sub></code></li>
	<li><code>s</code> and <code>sub</code> consist of uppercase and lowercase English letters and digits.</li>
	<li><code>old<sub>i</sub></code> and <code>new<sub>i</sub></code> are either uppercase or lowercase English letters or digits.</li>
</ul>


##  Top Community Optimal Approach

<details>
<summary>Click to expand</summary>

**Title**: [Java] Problems with the KMP approach | O(MN) solution
**Author**: [@tangj1905](https://leetcode.com/tangj1905/)
**Upvotes**: 12 👍
**Link**: [View Original Post](https://leetcode.com/problems/match-substring-after-replacement/solutions/2140523/)

---

I\'ve seen a handful of posts using the [KMP string matching algorithm](https://en.wikipedia.org/wiki/Knuth%E2%80%93Morris%E2%80%93Pratt_algorithm) to attempt this problem. If you\'re not familiar with the algorithm, I suggest you read into it - it\'s a really nice algorithm that can match a substring in linear time. I don\'t think using KMP for this problem is necessarily impossible, but there are a few important issues regarding how you would implement it. (I personally gave it a go for a few hours, but I couldn\'t come up with a modification to KMP that I could prove was correct.)

The difficulty lies in this bit: *how do you generate the longest-prefix-suffix table?*

Normally in KMP, you can just do a bit of backtracking to generate the table. Since we\'re not concerned with optional replacements, we know precisely which indices you can continue your iteration over, and the article linked above has a good breakdown on how to do this. In this problem, however, you have to think about where the substitutions could possibly take place\u2014ignoring this will cause your program to jump over indices where a potential match could be.

Here\'s a simple example of this:
``s = "1x23"``
``sub = "123"``
``mapping = [[\'1\', \'x\'], [\'2\', \'x\']] ``

Here, KMP will correctly match the `1`s. Using the given mappings, it will confidently match the `2` with the `x`, but then fail on the next character because `3` and `2` cannot match with each other. We want KMP to resume its search at `x`, but the normal implementation would have no way of knowing how to do that! In essence, we need to be able to communicate the fact that, given the mappings, `1 -> x` and `2 -> x`, the characters `1` and `2` are "indistinguishable" if the character in the original string is `x`, and the generated longest-prefix-suffix table needs to be able to take this into account. This is a complicated case that the KMP algorithm will not handle on its own.

Practically, one way you *might* be able to implement this is to weaken the problem a bit and to consider two characters to match if *there exists* a mapping that they share together. Or, in other words, characters `a` and `b` match if either `a == b` or there exists mappings `a -> x` and `b -> x` for some `x`. (Note that `a -> b` and `b -> a` also meet these criteria, since a character implicitly maps to itself.)

Then, the problem of whether two characters match boils down to whether they have any mappings in common, which can be solved efficiently using a [union find](https://en.wikipedia.org/wiki/Disjoint-set_data_structure) data structure. However, this scheme no longer guarantees the optimality of the longest-prefix-suffix table that is generated; consequently, there\'s a good chance you won\'t even have a linear time complexity anymore.

Even if you managed to implement this, I feel that the added complexity would negate any of the speedups. I think the brute-force method is likely the best one to use.
On that note, here\'s the code I have in Java. Besides using a 2d boolean matrix as a makeshift multiset, there isn\'t anything really special about the implementation.

```java
class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int m = sub.length(), n = s.length();
        final int RANGE = \'z\' - \'0\' + 1;
        
        boolean[][] multiMap = new boolean[RANGE][RANGE];
        for (char[] map : mappings) {
            char from = map[0], to = map[1];
            multiMap[from - \'0\'][to - \'0\'] = true;
        }
        // Now, we use a naive string matching algorithm
        // This will run in O(mn) time.
        for (int i = 0; i < n - m + 1; i++) {
            int j = 0;
            while (j < m) {
                char sc = s.charAt(i + j), subc = sub.charAt(j);
                if (sc != subc && !multiMap[subc - \'0\'][sc - \'0\'])
                    break;
                j++;
            }
            // Went the whole length of substring, return true:
            if (j == m)
                return true;
        }
        return false;
    }
}
```

</details>
