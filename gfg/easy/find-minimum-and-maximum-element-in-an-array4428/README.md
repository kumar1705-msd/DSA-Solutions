# Min and Max in Array

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array **arr[]**, find the minimum and maximum elements in the array.

 **Examples:** 

```
Input: arr[] = [1, 4, 3, 5, 8, 6]
Output: [1, 8]
Explanation: Minimum is 1 and maximum is 8
``` ```
Input: arr[] = [5, 5, 5, 5]
Output: [5, 5]
Explanation: Both min and max are 5.
``` ```
Input: arr[] = [10]
Output: [10, 10]
Explanation: Since there is single element, both min and max are same.
```

## Solution

**Language:** Java  
**Runtime:** 0.13 s  
**Memory:** N/A  
**Submitted:** 2026-12-23T14:32:46.037Z  

```java
class Solution {
    public ArrayList<Integer> getMinMax(int[] arr) {
        // code Here
        int max=Integer.MIN_VALUE;
        int min=Integer.MAX_VALUE;
                for(int i=0;i<arr.length;i++){
                    if(arr[i]>max)
                        max=arr[i];
                        
                    if(arr[i]<min)
                        min=arr[i];
                }
                
        ArrayList<Integer> result=new ArrayList<Integer>();
        result.add(min);
        result.add(max);
                
         return result;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/find-minimum-and-maximum-element-in-an-array4428/1)