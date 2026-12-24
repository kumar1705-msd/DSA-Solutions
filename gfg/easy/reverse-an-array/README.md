# Reverse Array

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array of integers **arr[]**, reverse the array in place.

 **Examples:** 

```
Input: arr = [1, 4, 3, 2, 6, 5]
Output: [5, 6, 2, 3, 4, 1]
Explanation: The elements of the array are [1, 4, 3, 2, 6, 5]. After reversing the array, the first element goes to the last position, the second element goes to the second last position and so on. Hence, the answer is [5, 6, 2, 3, 4, 1].
``` ```
Input: arr = [4, 5, 2]
Output: [2, 5, 4]
Explanation: The elements of the array are [4, 5, 2]. The reversed array will be [2, 5, 4].

``` ```
Input: arr = [1]
Output: [1]
Explanation: The array has only single element, hence the reversed array is same as the original.
```

## Solution

**Language:** Java  
**Runtime:** 0.87 s  
**Memory:** N/A  
**Submitted:** 2026-12-24T04:13:30.213Z  

```java
class Solution {
    public void reverseArray(int arr[]) {
        // code here
        int start=0,end=arr.length;
                for(int i=start;i<end-i-1;i++){
                    int temp=arr[i];
                    arr[i]=arr[end-i-1];
                    arr[end-i-1]=temp;
}
        
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/reverse-an-array/1)