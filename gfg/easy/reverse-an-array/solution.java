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