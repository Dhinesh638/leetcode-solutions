class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        

        
        // for(int i=0;i<n;i++)
        // {
        //     for(int j=0;j<a;j++)
        //     {
        //         if(operations[i][0]==nums[j])
        //         {
        //             nums[j]=operations[i][1];
        //             break;
        //         }
        //     }
        // }
        int n=operations.length;
        int a=nums.length;
        HashMap<Integer,Integer> arr=new HashMap<>();
        for(int i=0;i<a;i++)
        {
            arr.put(nums[i],i);
        }
        
        for(int i=0;i<n;i++)
        {
            int b=arr.get(operations[i][0]);
            nums[b]=operations[i][1];
            arr.remove(operations[i][0]);
            arr.put(nums[b],b);
        }
        return nums;
    }
}