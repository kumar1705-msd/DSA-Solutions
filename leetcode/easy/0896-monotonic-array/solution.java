class Solution {
    public boolean isMonotonic(int[] nums) {
         boolean isincre=true;
	    boolean isdecre=true;
	    for(int i=0;i<nums.length-1;i++){
	        for(int j=i+1;j<nums.length;j++){
	            if(nums[i]<nums[j]){
	                isdecre=false;
	            }
	            else if(nums[i]>nums[j]){
	                isincre=false;
	            }
	    }}
	    if(isincre|| isdecre)
	    	return true;
	    else return false;
	
        
    }
}