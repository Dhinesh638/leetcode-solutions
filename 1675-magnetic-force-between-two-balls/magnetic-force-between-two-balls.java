class Solution {
    public int maxDistance(int[] position, int m) {

        int a=position.length;
        Arrays.sort(position);
        int start=1;
        int end=position[a-1]-position[0];
        int ans=0;
        while(start<=end)
        {
            int mid=start+((end-start)/2);
            int c=1;
            int last=position[0];
            for(int i=0;i<a;i++)
            {
                if(position[i]-last >= mid)
                {
                    last=position[i];
                    c++;
                }
                else
                {
                    continue;
                }
            }
            if(c>=m)
            {
                ans=mid;
                start=mid+1;
            }
            else
            {
                end=mid-1;
            }
        }
        return ans;
    }
}