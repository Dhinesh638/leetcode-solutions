class Solution {
    public int minDays(int[] bloomDay, int m, int k) {

    int a=bloomDay.length;
    long b=(long)m*k;
    if(b>a)
    {
        return -1;
    }
    int start=Arrays.stream(bloomDay).min().getAsInt();
    int end=Arrays.stream(bloomDay).max().getAsInt();
    int ans=0;
    while(start<=end)
    {
        int mid=start+((end-start)/2);
        int e=0;
        int f=0;
        for(int i=0;i<a;)
        {
            int c=0;
            int d=1;
            int j=i;
            while(d<=k && j<=a-1)
            {
                if(bloomDay[j]<=mid)
                {
                    c++;
                }
                else
                {
                    c=0;
                    break;
                }
                d++;
                j++;
            }
            d=1;
            if(c==k)
            {
                i+=k;
                e++;
                c=0;
            }
            else
            {
                i++;
            }
        }
        if(e>=m)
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