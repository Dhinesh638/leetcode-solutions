class Solution {
    public int minSwaps(int[] nums) {
        
        int a=nums.length;
        int c=0;
        for(int i=0;i<a;i++)
        {
            if(nums[i]==1)
            {
                c++;
            }
        }
        int b=0;
        for(int i=0;i<c;i++)
        {
            if(nums[i]==0)
            {
                b++;
            }
        }
        int min=b;
        for(int i=c;i<a+c-1;i++)
        {
            if(nums[i-c]==0)
            {
                b--;
            }
            if(nums[i%a]==0)
            {
                b++;
            }
            if(b<min)
            {
                min=b;
            }
        }
        return min;
    }
}