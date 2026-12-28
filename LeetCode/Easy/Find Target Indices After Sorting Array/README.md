# Find Target Indices After Sorting Array

| Field | Value |
|-------|-------|
| **Platform** | LeetCode |
| **Difficulty** | Easy |
| **Language** | java |
| **Solved On** | December 28, 2026 |
| **Link** | [View Problem](https://leetcode.com/problems/find-target-indices-after-sorting-array/) |
| **Runtime** | 1 ms |
| **Memory** | 44.2 MB |

## Problem Description

<p>You are given a <strong>0-indexed</strong> integer array <code>nums</code> and a target element <code>target</code>.</p>

<p>A <strong>target index</strong> is an index <code>i</code> such that <code>nums[i] == target</code>.</p>

<p>Return <em>a list of the target indices of</em> <code>nums</code> after<em> sorting </em><code>nums</code><em> in <strong>non-decreasing</strong> order</em>. If there are no target indices, return <em>an <strong>empty</strong> list</em>. The returned list must be sorted in <strong>increasing</strong> order.</p>

<p>&nbsp;</p>
<p><span class="float-right -my-0.5 ml-2 inline-flex select-none items-center" data-example-lang-controls=""><span role="group" class="inline-flex h-6 items-center rounded-sd-md bg-sd-muted p-0.5" data-example-lang-toggle=""><button type="button" aria-pressed="true" class="h-5 max-w-[10rem] truncate whitespace-nowrap rounded-sd-sm border px-2 text-xs font-normal leading-none border-sd-border bg-sd-background text-sd-foreground">Original</button><button type="button" aria-pressed="false" class="h-5 max-w-[10rem] truncate whitespace-nowrap rounded-sd-sm border px-2 text-xs font-normal leading-none border-transparent text-sd-muted-foreground hover:text-sd-foreground">Java</button></span></span><strong class="example">Example 1:</strong></p>

<pre><strong>Input:</strong> nums = [1,2,5,2,3], target = 2
<strong>Output:</strong> [1,2]
<strong>Explanation:</strong> After sorting, nums is [1,<u><strong>2</strong></u>,<u><strong>2</strong></u>,3,5].
The indices where nums[i] == 2 are 1 and 2.
</pre>

<p><strong class="example">Example 2:</strong></p>

<pre><strong>Input:</strong> nums = [1,2,5,2,3], target = 3
<strong>Output:</strong> [3]
<strong>Explanation:</strong> After sorting, nums is [1,2,2,<u><strong>3</strong></u>,5].
The index where nums[i] == 3 is 3.
</pre>

<p><strong class="example">Example 3:</strong></p>

<pre><strong>Input:</strong> nums = [1,2,5,2,3], target = 5
<strong>Output:</strong> [4]
<strong>Explanation:</strong> After sorting, nums is [1,2,2,3,<u><strong>5</strong></u>].
The index where nums[i] == 5 is 4.
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;= nums.length &lt;= 100</code></li>
	<li><code>1 &lt;= nums[i], target &lt;= 100</code></li>
</ul>


##  Top Community Optimal Approach

<details>
<summary>Click to expand</summary>

**Title**: ✅Concise/Simple | Beats 100% | Explained Both O(n) & O(nlogn)
**Author**: [@rohan_21s](https://leetcode.com/rohan_21s/)
**Upvotes**: 82 👍
**Link**: [View Original Post](https://leetcode.com/problems/find-target-indices-after-sorting-array/solutions/1600903/)

---

# **1st Method [Sorting]:**
**Code:**
```
public List<Integer> targetIndices(int[] nums, int target) {        
        Arrays.sort(nums);
	    ArrayList<Integer> ans = new ArrayList<Integer>();
		 
        for(int i=0;i<nums.length;i++){
            if(nums[i] == target) ans.add(i);
        }
        return ans;  
		}
```
**Complexity Analysis:**
Time Complexity: O(nlogn)        *[As the array is being sorted]*
Space Complexity: O(1)      *[No extra space used]*

**Explanation:**
*  The array ```nums``` is sorted using ```Array.sort()``` method.
*  Then while traversing ```nums```, if any element equals the ```target``` its index is added in the ArrayList ```ans```.
* List  ```ans``` is then returned as answer.

# **2nd Method [Without Sorting/Optimal]:**
**Code:**
```
    public List<Integer> targetIndices(int[] nums, int target) {
         int belowTCount=0, tCount=0;    
        for(int n : nums){
            if(n<target)
                belowTCount++;
            else if(n==target)
                tCount++;
        }
        List<Integer> ans = new ArrayList<>();
            for(int t=0;t<tCount;t++)
                ans.add(belowTCount++);
    
        return ans;
    }
```
**Complexity Analysis:**
Time Complexity: O(n)        *[As no sorting is done]*
Space Complexity: O(1)      *[No extra space used]*

**Explanation:**
* While traversing ```nums```, these variable are used:
     ``` belowTCount```: To maintain the count of elements having lesser value than ```target```.
	 ```tCount```: To maintain the count of elements having value equal to ```target```.
	 
* 	Now, as you can see in the ```for-loop```, we are adding ```belowtCount```\'s value(increased after every iteration) to our list, as it lets us ignore the indexes which have lesser value than the ```target``` and only add indexes of elements equal to ```target```.
* 	This is the same thing we would have done if the array was sorted.
* 	List ```ans``` is then returned as answer.

**The above process mimics answer given after sorting without actually sorting.**


Do Upvote,if it helps you \uD83D\uDE00
Comment your doubts, if any \u270C



</details>
