class Solution {
    public int splitArray(int[] nums, int k) {
        
        int a=nums.length;
        int start=Arrays.stream(nums).max().getAsInt();
        int end=0;
        int ans=0;
        for(int i=0;i<a;i++)
        {
            end=end+nums[i];
        }
        while(start<=end)
        {
            int mid=start+((end-start)/2);
            int c=1;
            int sum=0;
            for(int i=0;i<a;i++)
            {
                sum=sum+nums[i];
                if(sum>mid)
                {
                    c++;
                    sum=0;
                    sum=sum+nums[i];
                }
            }
            if(c<=k)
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