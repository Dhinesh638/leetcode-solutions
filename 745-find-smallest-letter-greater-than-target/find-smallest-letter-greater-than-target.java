class Solution {
    public char nextGreatestLetter(char[] letters, char target) {
        
        // int a=letters.length;
        // HashMap<Integer,Character> arr=new HashMap<>();
        // for(int i=1;i<=26;i++)
        // {
        //     arr.put('a'+i-1,(char)('a'+i-1));
        // }
        // int b=target;
        // int d=0;
        // int min=Integer.MAX_VALUE;
        // for(int j=0;j<a;j++)
        // {
        //     int c=(int)(letters[j])-b;
        //     if(c>0 && c<min)
        //     {
        //         d=(int)(letters[j]);
        //         min=c;
        //     }
        // }
        // if(d==0)
        // {
        //     d=(int)(letters[0]);
        // }
        // return arr.get(d);

        int n=letters.length;
        int start=0;
        int end=n-1;
        char ans=letters[0];
        while(start <= end)
        {
            int mid=start+((end-start)/2);
            if(letters[mid] <= target)
            {
                start=mid+1;
            }
            else
            {
                ans=letters[mid];
                end=mid-1;
            }
        }
        return ans;

    }
}