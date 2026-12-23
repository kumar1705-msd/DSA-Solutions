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