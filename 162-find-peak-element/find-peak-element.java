class Solution {
    public int findPeakElement(int[] nums) {
        int n=nums.length;
    //    int b=nums[0];
    //    int c=0;
    //    for(int i=1;i<n;i++)
    //    {
    //     if(nums[i]>=b)
    //     {
    //         b=nums[i];
    //         c=i;
    //     }
    //    }
        int ans=0;
        if(n==1)
        {
            return 0;
        }
        else if(nums[0]>nums[1])
        {
            return 0;
        }
        else if(nums[n-1]>nums[n-2])
        {
            return n-1;
        }
        int start=1;
        int end=n-2;
        while(start<=end)
        {
            int mid=start+((end-start)/2);
            if(nums[mid]>nums[mid+1] && nums[mid]>nums[mid-1])
            {
                return mid;
            }
            else if(nums[mid]<nums[mid+1])
            {
                start=mid+1;
            }
            else if(nums[mid]<nums[mid-1])
            {
                end=mid-1;
            }
        }
       return -1;
    }
}