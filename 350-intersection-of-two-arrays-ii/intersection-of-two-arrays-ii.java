class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {

    //   int a=nums1.length;
    //   int b=nums2.length;
    //   int c=0;
    //   int d=0;
    //   if(a<b)
    //   {
    //     c=a;
    //   }
    //   else
    //   {
    //     c=b;
    //   }
    //   if(c==a)
    //   {
    //     d=b;
    //   }
    //   else
    //   {
    //     d=a;
    //   }
    //   boolean[] arr3=new boolean[d];
    //   ArrayList<Integer> arr=new ArrayList<>();
    //   for(int i=0;i<c;i++)
    //   {
    //     for(int j=0;j<d;j++)
    //     {
    //         if(c==a)
    //         {
    //         if(nums1[i]==nums2[j] && arr3[j]==false)
    //         {
    //             arr.add(nums1[i]);
    //             arr3[j]=true;
    //             break;
    //         }
    //         }
    //         else
    //         {
    //             if(nums2[i]==nums1[j] && arr3[j]==false)
    //             {
    //             arr.add(nums2[i]);
    //             arr3[j]=true;
    //             break;
    //             }
    //         }
    //     }
    //   }
    //   int e=arr.size();
    //   int[] arr1=new int[e];
    //   int f=0;
    //   for(int i:arr)
    //   {
    //     arr1[f]=i;
    //     f++;
    //   }
    //   return arr1;

    int a=nums1.length;
    int b=nums2.length;
    int c=0;
    if(a>=b)
    {
        c=a;
    }
    else
    {
        c=b;
    }
    HashMap<Integer,Integer> arr=new HashMap<>();
    for(int i=0;i<c;i++)
    {
        if(c==a)
        {
            arr.put(nums1[i],arr.getOrDefault(nums1[i],0)+1);
        }
        else
        {
            arr.put(nums2[i],arr.getOrDefault(nums2[i],0)+1);
        }
    }
    ArrayList<Integer> arr1=new ArrayList<>();
    if(c==a)
    {
        for(int i=0;i<b;i++)
        {
            if(arr.containsKey(nums2[i]))
            {
                arr1.add(nums2[i]);
                arr.put(nums2[i],arr.get(nums2[i])-1);
            }
            if(arr.getOrDefault(nums2[i],0)==0)
            {
                arr.remove(nums2[i]);
            }
        }
    }
    else
    {
        for(int i=0;i<a;i++)
        {
            if(arr.containsKey(nums1[i]))
            {
                arr1.add(nums1[i]);
                arr.put(nums1[i],arr.get(nums1[i])-1);
            }
            if(arr.getOrDefault(nums1[i],0)==0)
            {
                arr.remove(nums1[i]);
            }
        }
    }
    int[] num=arr1.stream().mapToInt(Integer::intValue).toArray();
    return num;
    }
}