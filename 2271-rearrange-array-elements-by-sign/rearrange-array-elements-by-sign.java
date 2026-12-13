class Solution {
    public int[] rearrangeArray(int[] nums) {

    // 1.

    //    int i=0;
    //    int j=1;
    //    while(i<j && j<nums.length)
    //    {
    //     if(i%2==0 && nums[i]>0)
    //     {
    //         i++;
    //         j++;
    //     }
    //     else if(i%2!=0 && nums[i]<0)
    //     {
    //         i++;
    //         j++;
    //     }
    //     else
    //     {
    //         int temp=nums[i];
    //         nums[i]=nums[j];
    //         nums[j]=temp;
    //         i++;
    //         j++;
    //     }
    //    }

    // 2.

    // int a=nums.length;
    // int[] arr=new int[a];
    // int j=0,k=a/2;
    // for(int i=0;i<a;i++)
    // {
    //     if(nums[i]>0)
    //     {
    //         arr[j]=nums[i];
    //         j++;
    //     }
    //     else
    //     {
    //         arr[k]=nums[i];
    //         k++;
    //     }
    // }
    // j=0;
    // k=a/2;
    // for(int i=0;i<a;i++)
    // {
    //     if(i%2==0)
    //     {
    //         nums[i]=arr[j];
    //         j++;
    //     }
    //     else
    //     {
    //         nums[i]=arr[k];
    //         k++;
    //     }
    // }
    //    return nums; 

    int b=0;
    int c=1;
    int a=nums.length;
    int[] arr=new int[a];

    for(int i=0;i<a;i++)
    {
        if(nums[i] > 0)
        {
            arr[b]=nums[i];
            b+=2;
        }
        else
        {
            arr[c]=nums[i];
            c+=2;
        }
    }
    return arr;
    }
}