class Solution {
    public int getCommon(int[] nums1, int[] nums2) {
        
        int a=nums1.length;
        int b=nums2.length;
        int i=0;
        int j=0;
        while(i<a && j<b)
        {
            if(nums1[i]==nums2[j])
            {
                return nums1[i];
            }
            else if(nums1[i]>nums2[j])
            {
                j++;
            }
            else
            {
                i++;
            }
        }
        return -1;
    }
}