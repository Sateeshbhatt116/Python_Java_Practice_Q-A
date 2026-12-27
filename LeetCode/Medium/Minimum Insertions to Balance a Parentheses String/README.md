# Minimum Insertions to Balance a Parentheses String

| Field | Value |
|-------|-------|
| **Platform** | LeetCode |
| **Difficulty** | Medium |
| **Language** | java |
| **Solved On** | December 27, 2026 |
| **Link** | [View Problem](https://leetcode.com/problems/minimum-insertions-to-balance-a-parentheses-string/) |
| **Runtime** | 10 ms |
| **Memory** | 47 MB |

## Problem Description

<p>You are given a parentheses string <code>s</code> containing only the characters <code>'('</code> and <code>')'</code>. A parentheses string is <strong>balanced</strong> if it can be formed using the following rules:</p>

<ul>
	<li>The empty string is balanced.</li>
	<li>If <code>A</code> is balanced, then <code>'('</code> + <code>A</code> + <code>'))'</code> is balanced.</li>
	<li>If <code>A</code> and <code>B</code> are balanced, then their concatenation is balanced.</li>
</ul>

<p>In other words, every left parenthesis <code>'('</code> must have a corresponding pair of two consecutive right parentheses <code>'))'</code> that comes after it, and every right parenthesis must belong to exactly one such matching pair.</p>

<p>For example, <code>"())"</code>, <code>"())(())))"</code> and <code>"(())())))"</code> are balanced, while <code>")()"</code>, <code>"()))"</code> and <code>"(()))"</code> are not balanced.</p>

<p>You can insert the characters <code>'('</code> and <code>')'</code> at any position of the string to balance it if needed.</p>

<p>Return the <strong>minimum</strong> number of insertions needed to make <code>s</code> balanced.</p>

<p>&nbsp;</p>
<p><span class="float-right -my-0.5 ml-2 inline-flex select-none items-center" data-example-lang-controls=""><span role="group" class="inline-flex h-6 items-center rounded-sd-md bg-sd-muted p-0.5" data-example-lang-toggle=""><button type="button" aria-pressed="true" class="h-5 max-w-[10rem] truncate whitespace-nowrap rounded-sd-sm border px-2 text-xs font-normal leading-none border-sd-border bg-sd-background text-sd-foreground">Original</button><button type="button" aria-pressed="false" class="h-5 max-w-[10rem] truncate whitespace-nowrap rounded-sd-sm border px-2 text-xs font-normal leading-none border-transparent text-sd-muted-foreground hover:text-sd-foreground">Java</button></span></span><strong class="example">Example 1:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">s = "(()))"</span></p>

<p><strong>Output:</strong> <span class="example-io">1</span></p>

<p><strong>Explanation:</strong></p>

<p>The second <code>'('</code> is matched with two consecutive <code>')'</code>, but the first <code>'('</code> has only one matching <code>')'</code>. We need to insert one more <code>')'</code> at the end to make the string <code>"(())))"</code>, which is balanced.</p>
</div>

<p><strong class="example">Example 2:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">s = "())"</span></p>

<p><strong>Output:</strong> <span class="example-io">0</span></p>

<p><strong>Explanation:</strong></p>

<p>The string is already balanced because its <code>'('</code> is followed by two consecutive <code>')'</code>, and both right parentheses belong to that matching pair.</p>
</div>

<p><strong class="example">Example 3:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">s = "))())("</span></p>

<p><strong>Output:</strong> <span class="example-io">3</span></p>

<p><strong>Explanation:</strong></p>

<p>Insert <code>'('</code> at the beginning to match the first <code>'))'</code>, and insert <code>'))'</code> at the end to match the last <code>'('</code>. Three insertions are needed in total.</p>
</div>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;= s.length &lt;= 10<sup>5</sup></code></li>
	<li><code>s</code> consists of <code>'('</code> and <code>')'</code> only.</li>
</ul>


##  Top Community Optimal Approach

<details>
<summary>Click to expand</summary>

**Title**: JAVA || Stack || O(n) || clean code with explanation
**Author**: [@Nikhil_Pall](https://leetcode.com/Nikhil_Pall/)
**Upvotes**: 15 👍
**Link**: [View Original Post](https://leetcode.com/problems/minimum-insertions-to-balance-a-parentheses-string/solutions/4295579/)

---

# Approach
1. Iterate through the string characters.

2. Use a stack to track opening parentheses \'(\' encountered.

3. For every closing parenthesis \')\', check if it pairs with the next character; if so, skip the next character.

4. If there\'s no matching closing parenthesis or open parenthesis left in the stack, increment the count.

5. Finally, count the remaining open parentheses in the stack and adjust the count accordingly.

# Complexity
- Time complexity: O(n)

- Space complexity: O(n)

# Code
```
class Solution {
    public int minInsertions(String s) {
        Stack<Character> stack=new Stack<>();
        int count=0;
        for(int i=0;i<s.length();i++){
            char c = s.charAt(i);
            if(c == \'(\'){
                stack.push(c);
            }
            else{
                if(i+1<s.length()&& s.charAt(i+1)==\')\'){
                    i++;
                }
                else {
                    count++;
                }
                
                if(!stack.isEmpty()){
                    stack.pop();
                }
                else{
                    count++;
                }
            }
        }
        count += 2*stack.size();
        return count;
    }
}
```

</details>
