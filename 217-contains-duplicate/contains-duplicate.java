class Solution {
    public boolean containsDuplicate(int[] nums) {

        int a=nums.length;
        // HashMap<Integer,Integer> arr=new HashMap<>();
        // for(int i=0;i<a;i++)
        // {
        //     arr.put(nums[i],arr.getOrDefault(nums[i],0)+1);
        // }
        // for(int i=0;i<a;i++)
        // {
        //     if(arr.get(nums[i])>1)
        //     {
        //         return true;
        //     }
        // }
        // return false;

        HashSet<Integer> arr=new HashSet<>();
        for(int i=0;i<a;i++)
        {
            arr.add(nums[i]);
        }
        if(arr.size()==a)
        {
            return false;
        }
        return true;
    }
}