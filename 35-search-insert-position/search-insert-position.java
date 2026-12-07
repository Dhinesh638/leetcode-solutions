class Solution {
    public int searchInsert(int[] nums, int target) {
        
        int n=nums.length;
        int a=n;
        for(int i=0;i<n;i++)
        {
            if(nums[i]>= target)
            {
                a=i;
                break;
            }
        }
        return a;
    }
}