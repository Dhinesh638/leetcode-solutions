class Solution {
    public boolean canAliceWin(int[] nums) {
        
        int a=nums.length;
        int sum=0;
        int sum1=0;
        for(int i=0;i<a;i++)
        {
            if(nums[i]<=9)
            {
                sum=sum+nums[i];
            }
            else
            {
                sum1=sum1+nums[i];
            }
        }
        if(sum>sum1 || sum1>sum)
        {
            return true;
        }
        else
        {
            return false;
        }

    }
}