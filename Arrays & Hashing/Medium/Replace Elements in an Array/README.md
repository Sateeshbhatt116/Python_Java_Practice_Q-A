# Replace Elements in an Array

| Field | Value |
|-------|-------|
| **Platform** | LeetCode |
| **Difficulty** | Medium |
| **Language** | java |
| **Solved On** | December 10, 2026 |
| **Tags** | Array, Hash Table, Simulation |
| **Link** | [View Problem](https://leetcode.com/problems/replace-elements-in-an-array/) |
| **Runtime** | 45 ms |
| **Memory** | 142.6 MB |

## Problem Description

<p>You are given a <strong>0-indexed</strong> array <code>nums</code> that consists of <code>n</code> <strong>distinct</strong> positive integers. Apply <code>m</code> operations to this array, where in the <code>i<sup>th</sup></code> operation you replace the number <code>operations[i][0]</code> with <code>operations[i][1]</code>.</p>

<p>It is guaranteed that in the <code>i<sup>th</sup></code> operation:</p>

<ul>
	<li><code>operations[i][0]</code> <strong>exists</strong> in <code>nums</code>.</li>
	<li><code>operations[i][1]</code> does <strong>not</strong> exist in <code>nums</code>.</li>
</ul>

<p>Return <em>the array obtained after applying all the operations</em>.</p>

<p>&nbsp;</p>
<p><span class="float-right -my-0.5 ml-2 inline-flex select-none items-center" data-example-lang-controls=""><span role="group" class="inline-flex h-6 items-center rounded-sd-md bg-sd-muted p-0.5" data-example-lang-toggle=""><button type="button" aria-pressed="true" class="h-5 max-w-[10rem] truncate whitespace-nowrap rounded-sd-sm border px-2 text-xs font-normal leading-none border-sd-border bg-sd-background text-sd-foreground">Original</button><button type="button" aria-pressed="false" class="h-5 max-w-[10rem] truncate whitespace-nowrap rounded-sd-sm border px-2 text-xs font-normal leading-none border-transparent text-sd-muted-foreground hover:text-sd-foreground">Java</button></span></span><strong class="example">Example 1:</strong></p>

<pre><strong>Input:</strong> nums = [1,2,4,6], operations = [[1,3],[4,7],[6,1]]
<strong>Output:</strong> [3,2,7,1]
<strong>Explanation:</strong> We perform the following operations on nums:
- Replace the number 1 with 3. nums becomes [<u><strong>3</strong></u>,2,4,6].
- Replace the number 4 with 7. nums becomes [3,2,<u><strong>7</strong></u>,6].
- Replace the number 6 with 1. nums becomes [3,2,7,<u><strong>1</strong></u>].
We return the final array [3,2,7,1].
</pre>

<p><strong class="example">Example 2:</strong></p>

<pre><strong>Input:</strong> nums = [1,2], operations = [[1,3],[2,1],[3,2]]
<strong>Output:</strong> [2,1]
<strong>Explanation:</strong> We perform the following operations to nums:
- Replace the number 1 with 3. nums becomes [<u><strong>3</strong></u>,2].
- Replace the number 2 with 1. nums becomes [3,<u><strong>1</strong></u>].
- Replace the number 3 with 2. nums becomes [<u><strong>2</strong></u>,1].
We return the array [2,1].
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>n == nums.length</code></li>
	<li><code>m == operations.length</code></li>
	<li><code>1 &lt;= n, m &lt;= 10<sup>5</sup></code></li>
	<li>All the values of <code>nums</code> are <strong>distinct</strong>.</li>
	<li><code>operations[i].length == 2</code></li>
	<li><code>1 &lt;= nums[i], operations[i][0], operations[i][1] &lt;= 10<sup>6</sup></code></li>
	<li><code>operations[i][0]</code> will exist in <code>nums</code> when applying the <code>i<sup>th</sup></code> operation.</li>
	<li><code>operations[i][1]</code> will not exist in <code>nums</code> when applying the <code>i<sup>th</sup></code> operation.</li>
</ul>


##  Top Community Optimal Approach

<details>
<summary>Click to expand</summary>

**Title**: ✅Linear 2 Pass || Intution
**Author**: [@Rowque](https://leetcode.com/Rowque/)
**Upvotes**: 42 👍
**Link**: [View Original Post](https://leetcode.com/problems/replace-elements-in-an-array/solutions/2111979/)

---

**Intuition**
    We need record the `index w.r.t to every original value` , for `updating the new values values later in operations at its index stored`.
	**Why??** We can only change the array if we have access to its index. For getting the access so that we can change its place with new value, we need to store index.
    **How??** We will use a data structure which stores key-value pair i.e **MAP**.
    
**Algorithm**:
 + We will simply create a array where we will store the index corresponding to its index.
 + While doing operations , we will just have to access the index of original we stored and replace the new value to its index and update that index correspoding to that new value.

# C++
     vector<int> arrayChange(vector<int>& A, vector<vector<int>>& op) {
        unordered_map<int,int> store;
        for(int i=0;i<A.size();i++) store[A[i]]=i;
        for(auto i:op){
            A[store[i[0]]]= i[1];           //replace value to its index
            store[i[1]]= store[i[0]];       //update new value with its index
        }
        return A;
    } 
	
# Java
    public int[] arrayChange(int[] A, int[][] op) {
        HashMap<Integer,Integer> store= new HashMap<>();
        for(int i=0;i<A.length;i++) store.put(A[i],i);
        for(var i:op){
            A[store.get(i[0])]= i[1];              //replace value to its index
            store.put(i[1],store.get(i[0]));       //update new value with its index
        }
        return A;
    }
Time - O(N)
Space- O(count of unqiue values)

</details>
