class Solution {
    public int firstUniqChar(String s) {
        
        int a=s.length();
        for(int i=0;i<a;i++)
        {
            int flag=0;
            char ch=s.charAt(i);
            for(int j=0;j<a;j++)
            {
                char ch1=s.charAt(j);
                if(ch==ch1 && i!=j)
                {
                    flag=1;
                    break;
                }
            }
            if(flag==0)
            {
                return i;
            }
        }
        return -1;
    }
}