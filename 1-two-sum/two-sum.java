class Solution {
    public int[] twoSum(int[] nums, int target) 
    {
    // int b=nums.length;
    //   for(int i=0;i<b;i++)
    //   {
    //     int a=0;
    //     for(int j=i+1;j<b;j++)
    //     {
    //         a=nums[i]+nums[j];
    //         if(a==target)
    //         {
    //             return new int[]{i,j};
    //         }
    //     }
    //   }  
    // return new int[]{};
    int a=nums.length;
    HashMap<Integer,Integer> arr=new HashMap<>();
    for(int i=0;i<a;i++)
    {
        int b=target-nums[i];
        if(arr.containsKey(b))
        {
            return new int[]{arr.get(b),i};
        }
        else
        {
        arr.put(nums[i],i);
        }
    }
    return new int[] {-1,-1};
    }
}