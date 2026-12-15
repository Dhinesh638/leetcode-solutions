class Solution {
    public int shipWithinDays(int[] weights, int days) {
        
        int a=weights.length;
        int start=Arrays.stream(weights).max().getAsInt();
        int sum=0;
        for(int i=0;i<a;i++)
        {
            sum=sum+weights[i];
        }
        int end=sum;
        int ans=0;
        int c=0;
        while(start<=end)
        {
            int sum1=0;
            c=0;
            int mid=start+((end-start)/2);
            for(int i=0;i<a;i++)
            {
                sum1=sum1+weights[i];
                if(sum1<=mid)
                {
                    continue;
                }
                else
                {
                    c++;
                    sum1=0;
                    sum1=sum1+weights[i];
                }
            }
            c++;
            if(c<=days)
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