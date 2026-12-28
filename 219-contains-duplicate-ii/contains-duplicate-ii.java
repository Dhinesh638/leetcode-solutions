// class Solution {
//     public boolean containsNearbyDuplicate(int[] nums, int k) {

// 1.brute force
        
//         int a=nums.length;
//         int i=0;
//         int j=i+1;

//         while((i<j && j<a))
//         {
//             if(nums[i]==nums[j])
//             {
//                 if(Math.abs(i-j)<=k)
//                 {
//                     return true;
//                 }
//                 else
//                 {
//                     j++;
//                 }
//             }
//             else
//             {
//                 j++;
//             }
//             if(j==a)
//             {
//                 i++;
//                 j=i+1;
//             }
//         }
//         return false;
//     }
// }

// 2. hashset

// class Solution {
//     public boolean containsNearbyDuplicate(int [] nums,int k)
//     {
//         HashSet<Integer> a=new HashSet<>();
//         int b=nums.length;
//         for(int i=0;i<b;i++)
//         {
//             if(a.contains(nums[i]))
//             {
//                 return true;
//             }
//             a.add(nums[i]);
//              if(i>=k)
//              {
//                 a.remove(nums[i-k]);
//              }
//         }
//         return false;
//     }
// }

// 3. hashmap

class Solution {
    public boolean containsNearbyDuplicate(int [] nums,int k)
    {
        int a=nums.length;
        HashMap<Integer,Integer> arr=new HashMap<>();
        for(int i=0;i<a;i++)
        {
            if(arr.containsKey(nums[i]))
            {
                if(i-arr.get(nums[i])<=k)
                {
                    return true;
                }
                arr.put(nums[i],i);
            }
            else
            {
                arr.put(nums[i],i);
            }
        }
    return false;
    }
}