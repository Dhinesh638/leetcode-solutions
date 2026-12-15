class Solution {
    public int smallestDivisor(int[] nums, int threshold) {

        int a=nums.length;
        int start=1;
        int end=Arrays.stream(nums).max().getAsInt();
        int ans=0;
        while(start<=end)
        {
            long sum=0;
            int mid=start+((end-start)/2);
            for(int i=0;i<a;i++)
            {
                int div=(nums[i]+mid-1)/mid;
                sum=sum+div;
            }
            if(sum<=threshold)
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