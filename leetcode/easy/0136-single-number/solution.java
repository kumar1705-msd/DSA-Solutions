class Solution {
    public int singleNumber(int[] nums) {
         int result=0;
	   // int arr[]={1,1,2,2,4};
	    for(int i=0;i<nums.length;i++)
	         result=result^nums[i];
        
    
    return result;
}}