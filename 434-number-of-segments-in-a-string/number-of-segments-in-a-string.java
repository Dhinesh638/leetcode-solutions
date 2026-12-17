class Solution {
    public int countSegments(String s) {

        int a=s.length();
        int c=0;
        for(int i=0;i<a;i++)
        {
            char ch=s.charAt(i);
            if(ch!=' ' && (i==0 || s.charAt(i-1)==' '))
            {
                c++;
            }
        }
        return c;
    }
}