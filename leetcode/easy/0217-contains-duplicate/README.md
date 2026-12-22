# Contains Duplicate

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an integer array `nums`, return `true` if any value appears **at least twice** in the array, and return `false` if every element is distinct.

 

Original
Java
 **Example 1:** 

 **Input:** nums = [1,2,3,1]

 **Output:** true

 **Explanation:** 

The element 1 occurs at the indices 0 and 3.

 **Example 2:** 

 **Input:** nums = [1,2,3,4]

 **Output:** false

 **Explanation:** 

All elements are distinct.

 **Example 3:** 

 **Input:** nums = [1,1,1,3,3,4,3,2,4,2]

 **Output:** true

 

 **Constraints:** 

- `1 <= nums.length <= 105`
- `-109 <= nums[i] <= 109`

## Solution

**Language:** Java  
**Runtime:** 44 ms (beats 5.15%)  
**Memory:** 101.4 MB (beats 78.94%)  
**Submitted:** 2026-12-22T14:53:07.744Z  

```java
class Solution {
    public boolean containsDuplicate(int[] nums) {
        Map<Integer,Integer> map=new HashMap<Integer,Integer>();
	    for(int i=0;i<nums.length;i++){
	        if(map.containsKey(nums[i]))map.put(nums[i],map.get(nums[i])+1);
	        else map.put(nums[i],1);
	        
	    }
	    for(Map.Entry<Integer,Integer> i:map.entrySet()){
	        if(i.getValue()>1){
	             return true;
	             
	        }
	    }
        
    
    return false;
}}
```

---

[View on LeetCode](https://leetcode.com/problems/contains-duplicate/)