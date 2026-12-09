 class Solution {
    public int[] searchRange(int[] nums, int target) {

        // int[] num1 = {-1, -1};

        // for (int i = 0; i < nums.length; i++) {

        //     if (nums[i] == target) {

        //         if (num1[0] == -1) {
        //             num1[0] = i;    
        //         }

        //         num1[1] = i;        
        //     }
        // }

        // return num1;

        int n=nums.length;
        int start=0;
        int end=n-1;
        int[] arr={-1,-1};
        while(start<=end)
        {
            int mid=start+((end-start)/2);
            if(nums[mid]==target)
            {
                arr[0]=mid;
                end=mid-1;

            }
            else if(nums[mid]<target)
            {
                start=mid+1;
            }
            else
            {
                end=mid-1;
            }

        }
        if(arr[0]!=-1)
        {
            start=0;
            end=n-1;
            while(start<=end)
        {
            int mid=start+((end-start)/2);
            if(nums[mid]==target)
            {
                arr[1]=mid;
                start=mid+1;
            }
            else if(nums[mid]<target)
            {
                start=mid+1;
            }
            else
            {
                end=mid-1;
            }

        }
        }
        return arr;
    }
}

   