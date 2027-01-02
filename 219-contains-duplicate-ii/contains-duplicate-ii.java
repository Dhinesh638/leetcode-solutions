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

class Solution {
    public boolean containsNearbyDuplicate(int [] nums,int k)
    {
        int a=nums.length;
        HashSet<Integer> arr=new HashSet<>();
        for(int i=0;i<a;i++)
        {
            if(arr.contains(nums[i]))
            {
                return true;
            }
            arr.add(nums[i]);
            if(i>=k)
            {
                arr.remove(nums[i-k]);
            }
            
        }
        return false;
    }
}

// 3. hashmap

// class Solution {
//     public boolean containsNearbyDuplicate(int [] nums,int k)
//     {
//         int a=nums.length;
//         HashMap<Integer,Integer> arr=new HashMap<>();
//         for(int i=0;i<a;i++)
//         {
//             if(arr.containsKey(nums[i]))
//             {
//                 if(i-arr.get(nums[i])<=k)
//                 {
//                     return true;
//                 }
//            arr.put(nums[i],i);
//         }
//     return false;
//     }
// }

// 4. arrlist (tle)

// int a=nums.length;
//         ArrayList<Integer> arr=new ArrayList<>();
//         for(int i=0;i<a;i++)
//         {
//             if(arr.size()>k)
//             {
//                 arr.remove(0);
//             }
//             if(arr.contains(nums[i]))
//             {
//                 return true;
//             }
//             arr.add(nums[i]);
            
//         }
//         return false;