class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        
        Arrays.sort(piles);
        int n=piles.length;
        int start=1;
        int end=piles[n-1];
        int ans=0;
        while(start<=end)
        {
            long c=0;
            int mid=start+((end-start)/2);
                for(int j=0;j<n;j++)
                {
                    if(mid >= piles[j])
                    {
                        c++;
                    }
                    else
                    {
                        c += (piles[j] + mid - 1L) / mid;
                    }
                }
                if(c<=h)
                {
                    ans=mid;
                    end=mid-1;
                }
                else
                {
                    start=mid+1;
                }
        }
        return ans;
    }
}