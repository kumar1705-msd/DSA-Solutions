# Monotonic Array

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

An array is **monotonic** if it is either monotone increasing or monotone decreasing.

An array `nums` is monotone increasing if for all `i <= j`, `nums[i] <= nums[j]`. An array `nums` is monotone decreasing if for all `i <= j`, `nums[i] >= nums[j]`.

Given an integer array `nums`, return `true` *if the given array is monotonic, or* `false` *otherwise*.

 

Original
Java
 **Example 1:** 

```
Input: nums = [1,2,2,3]
Output: true

```

 **Example 2:** 

```
Input: nums = [6,5,4,4]
Output: true

```

 **Example 3:** 

```
Input: nums = [1,3,2]
Output: false

```

 

 **Constraints:** 

- `1 <= nums.length <= 105`
- `-105 <= nums[i] <= 105`

## Solution

**Language:** Java  
**Runtime:** 3 ms (beats 64.59%)  
**Memory:** 84.9 MB (beats 19.54%)  
**Submitted:** 2026-12-23T14:21:08.561Z  

```java
class Solution {
    public boolean isMonotonic(int[] nums) {
         boolean isincre=true;
	    boolean isdecre=true;
	    for(int i=0;i<nums.length-1;i++){
	            if(nums[i]<nums[i+1])isdecre=false;
	            else if(nums[i]>nums[i+1])isincre=false;
	    }
	    if(isincre|| isdecre)
	    	return true;
	    else return false;
	
        
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/monotonic-array/)