class Solution {
    public int majorityElement(int[] nums) {
        
        // 1.

        // int a=nums.length;
        // HashMap<Integer,Integer> arr=new HashMap<>();
        // for(int i=0;i<a;i++)
        // {
        //     arr.put(nums[i],arr.getOrDefault(nums[i],0)+1);
        // }
        // int b=Collections.max(arr.values());

        // for(Map.Entry<Integer,Integer> i:arr.entrySet())
        // {
        //     if(i.getValue()==b)
        //     {
        //         return i.getKey();
        //     }
        // }
        // return-1;   

        // 2.

        int a=nums.length;
        int canditate=0;
        int count=0;
        for(int i=0;i<a;i++)
        {
            if(count==0)
            {
                canditate=nums[i];
            }

            if(canditate==nums[i])
            {
                count++;
            }
            else
            {
                count--;
            }
        }
    return canditate;
    }
}