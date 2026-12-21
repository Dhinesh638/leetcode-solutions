class Solution {
    public int peakIndexInMountainArray(int[] arr) {

        int a=arr.length;
        int start=1;
        int end=a-2;
        int ans=0;
        while(start<=end)
        {
            int mid=start+((end-start)/2);
            if(arr[mid]>arr[mid+1])
            {
                ans=mid;
                end=mid-1;
            }
            else
            {
                start=mid+1;
            }
        }
        return ans;
        
    }
}